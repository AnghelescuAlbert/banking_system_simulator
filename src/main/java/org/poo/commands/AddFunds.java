package org.poo.commands;

import org.poo.accounts.Account;
import org.poo.fileio.CommandInput;
import org.poo.user.User;

import java.util.ArrayList;

public class AddFunds implements Command {
    private final CommandInput commandInput;
    private final ArrayList<User> users;

    public AddFunds(CommandInput commandInput, ArrayList<User> users) {
        this.commandInput = commandInput;
        this.users = users;
    }

    @Override
    public void execute() {
        for (User user : users) {
            Account account = user.getAccount(commandInput.getAccount());
            if (account != null) {
                account.addBalance(commandInput.getAmount());
                return;
            }
        }
    }
}
