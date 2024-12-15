package org.poo.commands.debug;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import org.poo.commands.Command;
import org.poo.user.User;
import java.util.ArrayList;
import org.poo.fileio.CommandInput;

public final class PrintUsers implements Command {
    private final String commandName;
    private final int timestamp;
    private final ArrayList<User> users;
    private final ArrayNode output;
    private final ObjectMapper objectMapper;

    public PrintUsers(final ArrayNode output, final ObjectMapper objectMapper,
                      final CommandInput commandInput, final ArrayList<User> users) {
        this.output = output;
        this.objectMapper = objectMapper;
        this.commandName = commandInput.getCommand();
        this.timestamp = commandInput.getTimestamp();
        this.users = users;
    }

    @Override
    public void execute() {
        ObjectNode objectNode = objectMapper.createObjectNode();
        objectNode.put("command", commandName);
        objectNode.put("timestamp", timestamp);
        JsonNode node = objectMapper.valueToTree(users);

        objectNode.putIfAbsent("output", node);
        output.add(objectNode);
    }
}
