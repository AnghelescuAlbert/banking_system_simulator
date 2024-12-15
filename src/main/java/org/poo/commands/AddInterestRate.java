package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.accounts.Account;
import org.poo.fileio.CommandInput;
import org.poo.user.User;
import org.poo.utils.Utils;

import java.util.List;

/**
 * In this command and in the changeInterestRate I don't do anything because I don't
 * understand what should I do
 * from ocw, in refs these commands aren't tested, so I don't understand what I should do.
 */
public final class AddInterestRate implements Command {
    private final ArrayNode output;
    private final ObjectMapper objectMapper;
    private final CommandInput commandInput;
    private final List<User> users;

    public AddInterestRate(final ArrayNode output, final ObjectMapper objectMapper,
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
                    return;
                }
            }
        }
    }
}
