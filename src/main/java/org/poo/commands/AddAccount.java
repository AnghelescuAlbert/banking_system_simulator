package org.poo.commands;

import org.poo.accounts.Account;
import org.poo.accounts.AccountFactory;
import org.poo.transactions.Transaction;
import org.poo.transactions.TransactionFactory;
import org.poo.transactions.TransactionInput;
import org.poo.user.User;
import java.util.ArrayList;
import org.poo.fileio.CommandInput;
import org.poo.utils.Utils;

public final class AddAccount implements Command {
    private final ArrayList<User> users;
    private final CommandInput commandInput;

    public AddAccount(final CommandInput commandInput, final ArrayList<User> users) {
        this.users = users;
        this.commandInput = commandInput;
    }

    @Override
    public void execute() {
        String iban = Utils.generateIBAN();
        Account account = AccountFactory.createAccount(commandInput.getAccountType(), iban, 0,
                commandInput.getCurrency());

        for (User user : users) {
            if (user.getEmail().equals(commandInput.getEmail())) {
                user.addAccount(account);
                TransactionInput input = new TransactionInput.TransactionInputBuilder(
                        commandInput.getCommand(),
                        commandInput.getTimestamp(), "New account created")
                        .build();
                Transaction transaction = TransactionFactory.generateTransaction(input);
                user.addTransaction(transaction);
                account.addTransaction(transaction);
                break;
            }
        }
    }
}
