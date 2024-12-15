package org.poo.commands.debug;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.poo.accounts.Account;
import org.poo.commands.Command;
import org.poo.fileio.CommandInput;
import org.poo.transactions.Transaction;
import org.poo.user.User;

import java.util.ArrayList;
import java.util.List;

public final class Report implements Command {
    private final ArrayNode output;
    private final ObjectMapper objectMapper;
    private final CommandInput commandInput;
    private final List<User> users;

    public Report(final ArrayNode output, final ObjectMapper objectMapper,
                  final CommandInput commandInput, final List<User> users) {
        this.objectMapper = objectMapper;
        this.output = output;
        this.commandInput = commandInput;
        this.users = users;
    }
    @Override
    public void execute() {
        ObjectNode rootNode = objectMapper.createObjectNode();
        rootNode.put("command", commandInput.getCommand());
        rootNode.put("timestamp", commandInput.getTimestamp());
        ObjectNode objectNode = objectMapper.createObjectNode();
        List<Transaction> transactions = new ArrayList<>();
        for (User user : users) {
            for (Account account : user.getAccounts()) {
                if (account.getIBan().equals(commandInput.getAccount())) {
                    for (Transaction transaction : account.getTransactions()) {
                        if (transaction.getTimestamp() >= commandInput.getStartTimestamp()
                                && transaction.getTimestamp() <= commandInput.getEndTimestamp()) {
                            transactions.add(transaction);
                        }
                    }
                    objectNode.put("IBAN", commandInput.getAccount());
                    objectNode.put("balance", account.getBalance());
                    objectNode.put("currency", account.getCurrency());
                    ArrayNode arrayNode = objectMapper.createArrayNode();
                    for (Transaction transaction : transactions) {
                        arrayNode.add(objectMapper.valueToTree(transaction));
                    }
                    objectNode.set("transactions", arrayNode);
                    rootNode.set("output", objectNode);
                    output.add(rootNode);
                    return;
                }
            }
        }
        objectNode.put("description", "Account not found");
        objectNode.put("timestamp", commandInput.getTimestamp());
        rootNode.set("output", objectNode);
        output.add(rootNode);
    }
}
