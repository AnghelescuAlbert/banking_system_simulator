package org.poo.commands;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import org.poo.accounts.Account;
import org.poo.fileio.CommandInput;
import org.poo.user.User;

import java.util.ArrayList;

public class DeleteAccount implements Command {
    private final CommandInput commandInput;
    private final ArrayList<User> users;
    private final ArrayNode output;
    private final ObjectMapper objectMapper;

    public DeleteAccount(ArrayNode output, ObjectMapper objectMapper, CommandInput commandInput,
                         ArrayList<User> users) {
        this.output = output;
        this.objectMapper = objectMapper;
        this.commandInput = commandInput;
        this.users = users;
    }

    @Override
    public void execute() {
        for (User user : users) {
            if (user.getEmail().equals(commandInput.getEmail())
                    && user.removeAccount(commandInput.getAccount(), commandInput.getTimestamp())) {
                ObjectNode rootNode = objectMapper.createObjectNode();
                rootNode.put("command", commandInput.getCommand());
                rootNode.put("timestamp", commandInput.getTimestamp());
                ObjectNode outputNode = objectMapper.createObjectNode();
                outputNode.put("success", "Account deleted");
                outputNode.put("timestamp", commandInput.getTimestamp());
                rootNode.set("output", outputNode);
                output.add(rootNode);
                return;
            }
        }

        ObjectNode rootNode = objectMapper.createObjectNode();
        rootNode.put("command", commandInput.getCommand());
        rootNode.put("timestamp", commandInput.getTimestamp());
        ObjectNode outputNode = objectMapper.createObjectNode();
        outputNode.put("error", "Account couldn't be deleted - see org.poo.transactions for details");
        outputNode.put("timestamp", commandInput.getTimestamp());
        rootNode.set("output", outputNode);
        output.add(rootNode);
    }
}
