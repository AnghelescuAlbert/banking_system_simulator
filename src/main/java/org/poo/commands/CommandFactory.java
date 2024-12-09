package org.poo.commands;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.databind.node.ArrayNode;

import com.fasterxml.jackson.databind.node.ObjectNode;
import org.poo.user.User;
import java.util.ArrayList;
import org.poo.fileio.CommandInput;

public class CommandFactory {
    public Command getCommand(ArrayNode output, ObjectMapper objectMapper, CommandInput commandInput,
                              ArrayList<User> users) {
        switch(commandInput.getCommand()) {
            case "printUsers":
                return new PrintUsers(output, objectMapper, commandInput, users);
            case "addFunds":
                return new AddFunds(commandInput, users);
            case "addAccount":
                return new AddAccount(commandInput, users);
            case "createCard":
                return new CreateCard(commandInput, users);
            default:
                return null;
        }
    }
}
