package org.poo.commands;

import org.poo.ExchangeRateGraph;
import org.poo.accounts.Account;
import org.poo.fileio.CommandInput;
import org.poo.transactions.Transaction;
import org.poo.transactions.TransactionFactory;
import org.poo.transactions.TransactionInput;
import org.poo.user.User;

import java.util.ArrayList;

public final class SendMoney implements Command {
    private final CommandInput commandInput;
    private final ArrayList<User> users;
    private final ExchangeRateGraph graph;

    public SendMoney(final CommandInput commandInput,
                     final ArrayList<User> users, final ExchangeRateGraph graph) {
        this.commandInput = commandInput;
        this.users = users;
        this.graph = graph;
    }

    @Override
    public void execute() {
        User senderUser = null;
        Account sender = null;
        User receiverUser = null;
        Account receiver = null;
        for (User user : users) {
            if (user.getEmail().equals(commandInput.getEmail())) {
                sender = user.getAccount(commandInput.getAccount());
                if (sender == null) {
                    // the sender is not the owner of the account
                    return;
                }
                senderUser = user;
            }
            Account tmp = user.getAccount(commandInput.getReceiver());
            if (tmp != null) {
                receiver = tmp;
                receiverUser = user;
            }
        }
        if (sender == null || receiver == null) {
            return;
        }
        if (sender.getBalance() < commandInput.getAmount()) {
            TransactionInput input = new TransactionInput.TransactionInputBuilder(
                    "transaction", commandInput.getTimestamp(),
                    "Insufficient funds").build();
            Transaction transaction = TransactionFactory.generateTransaction(input);
            senderUser.addTransaction(transaction);
            sender.addTransaction(transaction);
            return;
        }
        double rate = 1;
        if (!sender.getCurrency().equals(receiver.getCurrency())) {
            rate = graph.getExchangeRate(sender.getCurrency(), receiver.getCurrency());
        }
        double amount = rate * commandInput.getAmount();
        receiver.addBalance(amount);
        sender.addBalance((-1) * commandInput.getAmount());

        TransactionInput input = new TransactionInput.TransactionInputBuilder(
                commandInput.getCommand(),
                commandInput.getTimestamp(), commandInput.getDescription())
                .setReceiverIBAN(commandInput.getReceiver())
                .setSenderIBAN(commandInput.getAccount())
                .setAmount(commandInput.getAmount() + " " + sender.getCurrency())
                .setTransferType("sent")
                .build();
        TransactionInput receiverInput = new TransactionInput.TransactionInputBuilder(
                commandInput.getCommand(),
                commandInput.getTimestamp(), commandInput.getDescription())
                .setReceiverIBAN(commandInput.getReceiver())
                .setSenderIBAN(commandInput.getAccount())
                .setAmount(amount + " " + receiver.getCurrency())
                .setTransferType("received")
                .build();
        Transaction transaction = TransactionFactory.generateTransaction(input);
        senderUser.addTransaction(transaction);
        sender.addTransaction(transaction);
        Transaction receiverTransaction = TransactionFactory.generateTransaction(receiverInput);
        receiver.addTransaction(receiverTransaction);
        receiverUser.addTransaction(receiverTransaction);
    }
}
