package org.poo.commands;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.databind.node.ArrayNode;

import com.fasterxml.jackson.databind.node.ObjectNode;
import org.poo.user.User;
import java.util.ArrayList;
import org.poo.fileio.CommandInput;

public class PrintUsers implements Command {
    private String commandName;
    private int timestamp;
    private ArrayList<User> users;
    ArrayNode output;
    ObjectMapper objectMapper;

    public PrintUsers(ArrayNode output, ObjectMapper objectMapper,
                      CommandInput commandInput, ArrayList<User> users) {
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
