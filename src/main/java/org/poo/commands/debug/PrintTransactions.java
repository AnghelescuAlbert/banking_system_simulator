package org.poo.commands.debug;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.poo.commands.Command;
import org.poo.fileio.CommandInput;
import org.poo.user.User;

import java.util.ArrayList;

public final class PrintTransactions implements Command {
    private final CommandInput commandInput;
    private final ArrayNode output;
    private final ObjectMapper objectMapper;
    private final ArrayList<User> users;

    public PrintTransactions(final ArrayNode output, final ObjectMapper objectMapper,
                             final CommandInput commandInput, final ArrayList<User> users) {
        this.commandInput = commandInput;
        this.output = output;
        this.objectMapper = objectMapper;
        this.users = users;
    }
    @Override
    public void execute() {
        for (User user : users) {
            if (commandInput.getEmail().equals(user.getEmail())) {
                ObjectNode objectNode = objectMapper.createObjectNode();
                objectNode.put("command", commandInput.getCommand());
                objectNode.put("timestamp", commandInput.getTimestamp());
                JsonNode jsonNode = objectMapper.valueToTree(user.getTransactions());
                objectNode.putIfAbsent("output", jsonNode);
                output.add(objectNode);
            }
        }
    }
}
