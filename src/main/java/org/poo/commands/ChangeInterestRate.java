package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.accounts.Account;
import org.poo.fileio.CommandInput;
import org.poo.transactions.TransactionFactory;
import org.poo.transactions.TransactionInput;
import org.poo.user.User;
import org.poo.utils.Utils;

import java.util.List;

public final class ChangeInterestRate implements Command {
    private final ArrayNode output;
    private final ObjectMapper objectMapper;
    private final CommandInput commandInput;
    private final List<User> users;

    public ChangeInterestRate(final ArrayNode output, final ObjectMapper objectMapper,
                              final CommandInput commandInput, final List<User> users) {
        this.objectMapper = objectMapper;
        this.output = output;
        this.commandInput = commandInput;
        this.users = users;
    }


    @Override
    public void execute() {
        for (User user : users) {
            for (Account account : user.getAccounts()) {
                if (account.getIBan().equals(commandInput.getAccount())
                        && !account.getType().equals("savings")) {
                    Utils.outputNotSavingsAccount(output, objectMapper, commandInput);
                    return;
                } else if (account.getIBan().equals(commandInput.getAccount())) {
                    String description = "Interest rate of the account changed to "
                            + commandInput.getInterestRate();
                    TransactionInput input = new TransactionInput.TransactionInputBuilder(
                            "transaction", commandInput.getTimestamp(), description)
                            .build();
                    user.addTransaction(TransactionFactory.generateTransaction(input));
                    return;
                }
            }
        }
    }
}
