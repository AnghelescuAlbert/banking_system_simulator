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

public class CommandFactory {
    public Command getCommand(ArrayNode output, ObjectMapper objectMapper, CommandInput commandInput,
                              ArrayList<User> users, ExchangeRateGraph graph) {
        switch(commandInput.getCommand()) {
            case "printUsers":
                return new PrintUsers(output, objectMapper, commandInput, users);
            case "printTransactions":
                return new PrintTransactions(output, objectMapper, commandInput, users);
            case "addFunds":
                return new AddFunds(commandInput, users);
            case "addAccount":
                return new AddAccount(commandInput, users);
            case "createCard":
                return new CreateCard(commandInput, users, false);
            case "createOneTimeCard":
                return new CreateCard(commandInput, users, true);
            case "deleteAccount":
                return new DeleteAccount(output, objectMapper, commandInput, users);
            case "deleteCard":
                return new DeleteCard(output, objectMapper, commandInput, users);
            case "payOnline":
                return new PayOnline(output, objectMapper, commandInput, users, graph);
            case "setMinimumBalance":
                return new SetMinBalance(commandInput, users);
            case "sendMoney":
                return new SendMoney(output, objectMapper, commandInput, users, graph);
            case "checkCardStatus":
                return new CheckCardStatus(output, objectMapper, commandInput, users);
            case "setAlias":
                return new SetAlias(commandInput, users);
            case "splitPayment":
                return new SplitPayment(commandInput, users, graph);
            case "report":
                return new Report(output, objectMapper, commandInput, users);
            case "spendingsReport":
                return new SpendingReport(output, objectMapper, commandInput, users);
            case "addInterestRate", "addInterest":
                return new AddInterestRate(output, objectMapper, commandInput, users);
            case "changeInterestRate":
                return new ChangeInterestRate(output, objectMapper, commandInput, users);
            default:
                return null;
        }
    }
}
