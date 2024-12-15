package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;

import org.poo.accounts.Account;
import org.poo.accounts.Card;
import org.poo.fileio.CommandInput;
import org.poo.transactions.Transaction;
import org.poo.transactions.TransactionFactory;
import org.poo.transactions.TransactionInput;
import org.poo.user.User;
import org.poo.utils.Utils;

import java.util.ArrayList;

public final class CheckCardStatus implements Command {
    private final CommandInput commandInput;
    private final ArrayList<User> users;
    private final ArrayNode output;
    private final ObjectMapper objectMapper;

    public CheckCardStatus(final ArrayNode output, final ObjectMapper objectMapper,
                           final CommandInput commandInput, final ArrayList<User> users) {
        this.commandInput = commandInput;
        this.users = users;
        this.output = output;
        this.objectMapper = objectMapper;
    }

    @Override
    public void execute() {
        for (User user : users) {
            for (Account account : user.getAccounts()) {
                for (Card card : account.getCards()) {
                    if (card.getCardNumber().equals(commandInput.getCardNumber())) {
                        if (card.getStatus().equals("active")) {
                            if (account.getBalance() <= account.getMinBalance()) {
                                card.setStatus("frozen");
                                TransactionInput input = new TransactionInput
                                        .TransactionInputBuilder(
                                        commandInput.getCommand(), commandInput.getTimestamp(),
                                        "You have reached the minimum amount of funds, "
                                                + "the card will be frozen").build();
                                Transaction transaction = TransactionFactory
                                        .generateTransaction(input);
                                user.addTransaction(transaction);
                                account.addTransaction(transaction);
                            }
                        } else if (card.getStatus().equals("blocked")) {
                            Utils.outputCardNotFound(output, objectMapper, commandInput);
                        }
                        return;
                    }
                }
            }
        }
        Utils.outputCardNotFound(output, objectMapper, commandInput);
    }
}
