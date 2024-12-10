package org.poo.commands;

import org.poo.fileio.CommandInput;
import org.poo.user.User;

import java.util.ArrayList;

public class CheckCardStatus implements Command {
    private final CommandInput commandInput;
    private final ArrayList<User> users;

    public CheckCardStatus(CommandInput commandInput, ArrayList<User> users) {
        this.commandInput = commandInput;
        this.users = users;
    }

    @Override
    public void execute() {

    }
}
