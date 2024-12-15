package org.poo.commands;

import org.poo.accounts.Account;
import org.poo.fileio.CommandInput;
import org.poo.user.User;

import java.util.ArrayList;

public final class SetMinBalance implements Command {
    private final CommandInput commandInput;
    private final ArrayList<User> users;

    public SetMinBalance(final CommandInput commandInput,
                         final ArrayList<User> users) {
        this.commandInput = commandInput;
        this.users = users;
    }
    @Override
    public void execute() {
        for (User user : users) {
            Account account = user.getAccount(commandInput.getAccount());
            if (account != null) {
                account.setMinBalance(commandInput.getMinBalance());
                return;
            }
        }
    }
}
