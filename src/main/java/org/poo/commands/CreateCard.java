package org.poo.commands;

import org.poo.accounts.Account;
import org.poo.accounts.Card;
import org.poo.fileio.CommandInput;
import org.poo.user.User;
import org.poo.utils.Utils;

import java.util.ArrayList;

public class CreateCard implements Command {
    private CommandInput commandInput;
    private ArrayList<User> users;

    public CreateCard(CommandInput commandInput, ArrayList<User> users) {
        this.commandInput = commandInput;
        this.users = users;
    }

    @Override
    public void execute() {
        for (User user : users) {
            for (Account account : user.getAccounts()) {
                if (account.getIBAN().equals(commandInput.getAccount())) {
                    Card card = new Card(Utils.generateCardNumber(), "active");
                    account.addCard(card);
                    break;
                }
            }
        }
    }
}
