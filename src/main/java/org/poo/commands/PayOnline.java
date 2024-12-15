package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.poo.ExchangeRateGraph;
import org.poo.accounts.Account;
import org.poo.accounts.Card;
import org.poo.fileio.CommandInput;
import org.poo.transactions.Transaction;
import org.poo.transactions.TransactionFactory;
import org.poo.transactions.TransactionInput;
import org.poo.user.User;
import org.poo.utils.Utils;

import java.util.ArrayList;

public class PayOnline implements Command {
    private CommandInput commandInput;
    private ArrayList<User> users;
    private ExchangeRateGraph graph;
    private ArrayNode output;
    private ObjectMapper objectMapper;

    public PayOnline(ArrayNode output, ObjectMapper objectMapper,CommandInput commandInput,
                     ArrayList<User> users, ExchangeRateGraph graph) {
        this.commandInput = commandInput;
        this.users = users;
        this.graph = graph;
        this.output = output;
        this.objectMapper = objectMapper;
    }
/*
* {
    "timestamp" : 21,
    "description" : "Card payment",
    "amount" : 346.6666666666667,
    "commerciant" : "KFC"
  }*/
    @Override
    public void execute() {
        for (User user : users) {
            if (user.getEmail().equals(commandInput.getEmail())) {
                for (Account account : user.getAccounts()) {
                    for (Card card : account.getCards()) {
                        if (card.getCardNumber().equals(commandInput.getCardNumber())
                                    && card.getStatus().equals("active")) {
                            double rate = 1;
                            if (!commandInput.getCurrency().equals(account.getCurrency())) {
                                rate = graph.getExchangeRate(commandInput.getCurrency(), account.getCurrency());
                            }
                            double amount = rate * commandInput.getAmount();
                            if (account.getBalance() >= amount) {
                                account.addBalance((-1) * amount);
                                account.addPayment(commandInput.getTimestamp(), "Card payment",
                                        amount, commandInput.getCommerciant());
                                TransactionInput input = new TransactionInput.TransactionInputBuilder(
                                        commandInput.getCommand(), commandInput.getTimestamp(), "Card payment")
                                        .setRealAmount(amount)
                                        .setCommerciant(commandInput.getCommerciant())
                                        .build();
                                Transaction transaction = TransactionFactory.generateTransaction(input);
                                user.addTransaction(transaction);
                                account.addTransaction(transaction);

                                if (card.isOneTimeCard()) {
                                    card.setStatus("blocked");
                                    input = new TransactionInput.TransactionInputBuilder
                                            ("deleteCard", commandInput.getTimestamp(),
                                                    "The card has been destroyed")
                                            .setAccount(account.getIBAN())
                                            .setCard(commandInput.getCardNumber())
                                            .setCardHolder(commandInput.getEmail())
                                            .build();
                                    user.addTransaction(TransactionFactory.generateTransaction(input));

                                    Card createdCard = new Card(Utils.generateCardNumber(),
                                            "active", true);
                                    account.addCard(createdCard);

                                    input = new TransactionInput.TransactionInputBuilder
                                            ("createCard", commandInput.getTimestamp(),
                                                    "New card created")
                                            .setCardHolder(commandInput.getEmail())
                                            .setCard(createdCard.getCardNumber())
                                            .setAccount(account.getIBAN())
                                            .build();
                                    user.addTransaction(TransactionFactory.generateTransaction(input));

                                }
                            } else {
                                TransactionInput input = new TransactionInput.TransactionInputBuilder(
                                        "transaction", commandInput.getTimestamp(),
                                        "Insufficient funds").build();
                                Transaction transaction = TransactionFactory.generateTransaction(input);
                                user.addTransaction(transaction);
                                account.addTransaction(transaction);
                            }
                            return;
                        } else if (card.getCardNumber().equals(commandInput.getCardNumber()) &&
                                card.getStatus().equals("frozen")) {
                            TransactionInput input = new TransactionInput.TransactionInputBuilder(
                                    "transaction", commandInput.getTimestamp(),
                                    "The card is frozen").build();
                            Transaction transaction = TransactionFactory.generateTransaction(input);
                            user.addTransaction(transaction);
                            account.addTransaction(transaction);
                            return;
                        }
                    }
                }
            }
        }

        Utils.outputCardNotFound(output, objectMapper, commandInput);
    }
}
