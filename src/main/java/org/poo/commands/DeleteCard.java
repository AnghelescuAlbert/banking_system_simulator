package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.poo.accounts.Account;
import org.poo.accounts.Card;
import org.poo.fileio.CommandInput;
import org.poo.user.User;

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
                        return;
                    }
                }
            }
        }
        ObjectNode rootNode = objectMapper.createObjectNode();
        rootNode.put("command", commandInput.getCommand());
        rootNode.put("timestamp", commandInput.getTimestamp());
        ObjectNode objectNode = objectMapper.createObjectNode();
        objectNode.put("timestamp", commandInput.getTimestamp());
        objectNode.put("description", "Card not found");
        rootNode.set("output", objectNode);
    }
}
