package org.poo.commands;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.databind.node.ArrayNode;

import com.fasterxml.jackson.databind.node.ObjectNode;
import org.poo.accounts.Account;
import org.poo.generator.Generator;
import org.poo.user.User;
import java.util.ArrayList;
import org.poo.fileio.CommandInput;
import org.poo.utils.Utils;

public class AddAccount implements Command {
    private ArrayList<User> users;
    private CommandInput commandInput;

    public AddAccount(CommandInput commandInput, ArrayList<User> users) {
        this.users = users;
        this.commandInput = commandInput;
    }

    @Override
    public void execute() {
        String iban = Utils.generateIBAN();
        Account account = Generator.generateAccount(commandInput.getAccountType(), iban, 0,
                commandInput.getCurrency());

        for (User user : users) {
            if (user.getEmail().equals(commandInput.getEmail())) {
                user.addAccount(account);
                break;
            }
        }
    }
}
