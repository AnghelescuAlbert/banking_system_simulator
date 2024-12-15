package org.poo.commands.debug;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.poo.accounts.Account;
import org.poo.commands.Command;
import org.poo.fileio.CommandInput;
import org.poo.payments.Commerciant;
import org.poo.payments.Payment;
import org.poo.user.User;

import java.util.Comparator;
import java.util.ArrayList;
import java.util.List;

public final class SpendingReport implements Command {
    private final ArrayNode output;
    private final ObjectMapper objectMapper;
    private final CommandInput commandInput;
    private final List<User> users;

    public SpendingReport(final ArrayNode output, final ObjectMapper objectMapper,
                          final CommandInput commandInput, final List<User> users) {
        this.output = output;
        this.objectMapper = objectMapper;
        this.commandInput = commandInput;
        this.users = users;
    }
    @Override
    public void execute() {
        List<Commerciant> commerciants = new ArrayList<>();
        ObjectNode rootNode = objectMapper.createObjectNode();
        rootNode.put("command", commandInput.getCommand());
        rootNode.put("timestamp", commandInput.getTimestamp());
        ObjectNode outputNode = objectMapper.createObjectNode();
        ArrayNode transactionsNode = objectMapper.createArrayNode();
        for (User user : users) {
            for (Account account : user.getAccounts()) {
                if (account.getIBan().equals(commandInput.getAccount())
                        && account.getType().equals("classic")) {
                    outputNode.put("IBAN", account.getIBan());
                    outputNode.put("balance", account.getBalance());
                    outputNode.put("currency", account.getCurrency());
                    for (Payment transaction : account.getPaymentHistory()) {
                        if (transaction.getTimestamp() >= commandInput.getStartTimestamp()
                                && transaction.getTimestamp() <= commandInput.getEndTimestamp()) {
                            transactionsNode.add(objectMapper.valueToTree(transaction));
                            boolean found = false;
                            for (Commerciant commerciant : commerciants) {
                                if (commerciant.getCommerciant().equals(
                                        transaction.getCommerciant())) {
                                    commerciant.addToTotal(transaction.getAmount());
                                    found = true;
                                    break;
                                }
                            }
                            if (!found) {
                                Commerciant commerciant =
                                        new Commerciant(transaction.getCommerciant());
                                commerciant.addToTotal(transaction.getAmount());
                                commerciants.add(commerciant);
                            }
                        }
                    }
                    commerciants.sort(Comparator.comparing(commerciant ->
                            commerciant.getCommerciant().charAt(0)));
                    ArrayNode commerciantsNode = objectMapper.createArrayNode();
                    for (Commerciant commerciant : commerciants) {
                        commerciantsNode.add(objectMapper.valueToTree(commerciant));
                    }
                    outputNode.set("transactions", transactionsNode);
                    outputNode.set("commerciants", commerciantsNode);
                    rootNode.set("output", outputNode);
                    output.add(rootNode);
                    return;
                } else if (account.getIBan().equals(commandInput.getAccount())
                        && account.getType().equals("savings")) {
                    outputNode.put("error", "This kind of report is not "
                            + "supported for a saving account");
                    rootNode.set("output", outputNode);
                    output.add(rootNode);
                    return;
                }
            }
        }

        outputNode.put("description", "Account not found");
        outputNode.put("timestamp", commandInput.getTimestamp());
        rootNode.set("output", outputNode);
        output.add(rootNode);
    }
}
