package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;

import org.poo.ExchangeRateGraph;
import org.poo.commands.debug.PrintTransactions;
import org.poo.commands.debug.PrintUsers;
import org.poo.commands.debug.Report;
import org.poo.commands.debug.SpendingReport;
import org.poo.user.User;
import java.util.ArrayList;
import org.poo.fileio.CommandInput;

public final class CommandFactory {
    /**
     *
     * @param output
     * @param objectMapper
     * @param commandInput
     * @param users
     * @param graph
     * @return
     */
    public Command getCommand(final ArrayNode output, final ObjectMapper objectMapper,
                              final CommandInput commandInput,
                              final ArrayList<User> users, final ExchangeRateGraph graph) {
        return switch (commandInput.getCommand()) {
            case "printUsers" -> new PrintUsers(output, objectMapper, commandInput, users);
            case "printTransactions" -> new PrintTransactions(output, objectMapper,
                    commandInput, users);
            case "addFunds" -> new AddFunds(commandInput, users);
            case "addAccount" -> new AddAccount(commandInput, users);
            case "createCard" -> new CreateCard(commandInput, users, false);
            case "createOneTimeCard" -> new CreateCard(commandInput, users, true);
            case "deleteAccount" -> new DeleteAccount(output, objectMapper, commandInput, users);
            case "deleteCard" -> new DeleteCard(commandInput, users);
            case "payOnline" -> new PayOnline(output, objectMapper, commandInput, users, graph);
            case "setMinimumBalance" -> new SetMinBalance(commandInput, users);
            case "sendMoney" -> new SendMoney(commandInput, users, graph);
            case "checkCardStatus" -> new CheckCardStatus(output, objectMapper,
                    commandInput, users);
            case "setAlias" -> new SetAlias(commandInput, users);
            case "splitPayment" -> new SplitPayment(commandInput, users, graph);
            case "report" -> new Report(output, objectMapper, commandInput, users);
            case "spendingsReport" -> new SpendingReport(output, objectMapper, commandInput, users);
            case "addInterestRate", "addInterest" -> new AddInterestRate(output, objectMapper,
                    commandInput, users);
            case "changeInterestRate" -> new ChangeInterestRate(output, objectMapper,
                    commandInput, users);
            default -> null;
        };
    }
}
