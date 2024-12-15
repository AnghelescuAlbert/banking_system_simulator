package org.poo.commands;

import org.poo.accounts.Account;
import org.poo.fileio.CommandInput;
import org.poo.user.User;

import java.util.List;

public final class SetAlias implements Command {
    private final CommandInput commandInput;
    private final List<User> users;

    public SetAlias(final CommandInput commandInput, final List<User> users) {
        this.commandInput = commandInput;
        this.users = users;
    }

    @Override
    public void execute() {
        for (User user : users) {
            if (user.getEmail().equals(commandInput.getEmail())) {
                for (Account account : user.getAccounts()) {
                    account.setAlias(commandInput.getAccount(), commandInput.getAlias());
                }
            }
        }
    }
}
