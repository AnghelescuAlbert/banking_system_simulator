package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.accounts.Account;
import org.poo.fileio.CommandInput;
import org.poo.transactions.Transaction;
import org.poo.transactions.TransactionFactory;
import org.poo.transactions.TransactionInput;
import org.poo.user.User;
import org.poo.utils.Utils;

import java.util.ArrayList;

public class DeleteCard implements Command {
    private final ArrayList<User> users;
    private final CommandInput commandInput;
    private final ArrayNode output;
    private final ObjectMapper objectMapper;

    public DeleteCard(ArrayNode output, ObjectMapper objectMapper,CommandInput commandInput, ArrayList<User> users) {
        this.commandInput = commandInput;
        this.users = users;
        this.output = output;
        this.objectMapper = objectMapper;
    }

    @Override
    public void execute() {
        for (User user : users) {
            if (user.getEmail().equals(commandInput.getEmail())) {
                for (Account account : user.getAccounts()) {
                    if (account.removeCard(commandInput.getCardNumber())) {
                        TransactionInput input = new TransactionInput.TransactionInputBuilder(commandInput.getCommand(),
                                commandInput.getTimestamp(), "The card has been destroyed")
                                .setCard(commandInput.getCardNumber())
                                .setCardHolder(user.getEmail())
                                .setAccount(account.getIBAN())
                                .build();
                        Transaction transaction = TransactionFactory.generateTransaction(input);
                        user.addTransaction(transaction);
                        account.addTransaction(transaction);
                        return;
                    }
                }
            }
        }
    }
}
