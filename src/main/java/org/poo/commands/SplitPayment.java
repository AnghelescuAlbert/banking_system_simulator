package org.poo.commands;

import org.poo.ExchangeRateGraph;
import org.poo.accounts.Account;
import org.poo.fileio.CommandInput;
import org.poo.transactions.Transaction;
import org.poo.transactions.TransactionFactory;
import org.poo.transactions.TransactionInput;
import org.poo.user.User;

import java.util.List;

public final class SplitPayment implements Command {
    private final CommandInput commandInput;
    private final List<User> users;
    private final ExchangeRateGraph graph;

    public SplitPayment(final CommandInput commandInput, final List<User> users,
                        final ExchangeRateGraph graph) {
        this.commandInput = commandInput;
        this.users = users;
        this.graph = graph;
    }

    @Override
    public void execute() {
        List<String> ibans = commandInput.getAccounts();
        double paymentAmount = commandInput.getAmount() / ibans.size();
        String ibanInsufficientFunds = null;
        String description = "Split payment of " + commandInput.getAmount() + "0 "
                + commandInput.getCurrency();
        for (String iban : ibans) {
            for (User user : users) {
                for (Account account : user.getAccounts()) {
                    if (iban.equals(account.getIBan())) {
                        double rate = graph.getExchangeRate(commandInput.getCurrency(),
                                account.getCurrency());
                        if ((paymentAmount * rate) > account.getBalance()) {
                            ibanInsufficientFunds = account.getIBan();
                        }
                    }
                }
            }
        }
        if (ibanInsufficientFunds == null) {
            for (User user : users) {
                for (Account account : user.getAccounts()) {
                    if (ibans.contains(account.getIBan())) {
                        double rate = graph.getExchangeRate(commandInput.getCurrency(),
                                account.getCurrency());
                        account.addBalance((-1) * paymentAmount * rate);
                        TransactionInput input = new TransactionInput.TransactionInputBuilder(
                                commandInput.getCommand(),
                                commandInput.getTimestamp(), description)
                                .setCurrency(commandInput.getCurrency())
                                .setRealAmount(paymentAmount)
                                .setInvolvedAccounts(ibans)
                                .build();
                        Transaction transaction = TransactionFactory.generateTransaction(input);
                        user.addTransaction(transaction);
                        account.addTransaction(transaction);
                    }
                }
            }
        } else {
            String error = "Account " + ibanInsufficientFunds + " has insufficient funds "
                    + "for a split payment.";
            for (User user : users) {
                for (Account account : user.getAccounts()) {
                    if (ibans.contains(account.getIBan())) {
                        TransactionInput input = new TransactionInput.TransactionInputBuilder(
                                "splitPaymentError", commandInput.getTimestamp(),
                                        description)
                                .setCurrency(commandInput.getCurrency())
                                .setRealAmount(paymentAmount)
                                .setInvolvedAccounts(ibans)
                                .setError(error)
                                .build();
                        Transaction transaction = TransactionFactory.generateTransaction(input);
                        user.addTransaction(transaction);
                        account.addTransaction(transaction);
                    }
                }
            }

        }
    }
}
