package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.poo.ExchangeRateGraph;
import org.poo.accounts.Account;
import org.poo.accounts.Card;
import org.poo.fileio.CommandInput;
import org.poo.user.User;

import java.util.ArrayList;

public class PayOnline implements Command {
    private CommandInput commandInput;
    private ArrayList<User> users;
    private ExchangeRateGraph graph;
    private ArrayNode output;
    private ObjectMapper objectMapper;

    public PayOnline(ArrayNode output, ObjectMapper objectMapper,CommandInput commandInput,
                     ArrayList<User> users, ExchangeRateGraph graph) {
        this.commandInput = commandInput;
        this.users = users;
        this.graph = graph;
        this.output = output;
        this.objectMapper = objectMapper;
    }
//  "command" : "payOnline",
//          "output" : {
//        "timestamp" : 14,
//                "description" : "Card not found"
//    },
    @Override
    public void execute() {
        for (User user : users) {
            if (user.getEmail().equals(commandInput.getEmail())) {
                for (Account account : user.getAccounts()) {
                    for (Card card : account.getCards()) {
                        if (card.getCardNumber().equals(commandInput.getCardNumber())
                                    && card.getStatus().equals("active")) {
                            double rate = 1;
                            if (!commandInput.getCurrency().equals(account.getCurrency())) {
                                rate = graph.getExchangeRate(account.getCurrency(), commandInput.getCurrency());
                            }
                            double amount = rate * commandInput.getAmount();
                            System.out.println(card.getCardNumber());
                            System.out.println(account.getBalance() + " " + amount);
                            System.out.println(commandInput.getCurrency() + " " + rate + " " + account.getCurrency());
                            if (account.getBalance() >= amount) {
                                account.addBalance((-1) * amount);
                                account.addPayment(commandInput.getTimestamp(), commandInput.getDescription(),
                                        amount, commandInput.getCommerciant());
                                if (card.isOneTimeCard()) {
                                    card.setStatus("blocked");
                                }
                                return;
                            } else {
                                return;
                            }
                        }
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

        output.add(rootNode);
    }
}
