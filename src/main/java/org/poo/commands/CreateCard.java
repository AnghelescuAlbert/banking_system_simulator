package org.poo.commands;

import org.poo.accounts.Account;
import org.poo.accounts.Card;
import org.poo.fileio.CommandInput;
import org.poo.transactions.Transaction;
import org.poo.transactions.TransactionFactory;
import org.poo.transactions.TransactionInput;
import org.poo.user.User;
import org.poo.utils.Utils;

import java.util.ArrayList;

public final class CreateCard implements Command {
    private final CommandInput commandInput;
    private final boolean isOneTimeCard;
    private final ArrayList<User> users;

    public CreateCard(final CommandInput commandInput, final ArrayList<User> users,
                      final boolean isOneTimeCard) {
        this.commandInput = commandInput;
        this.isOneTimeCard = isOneTimeCard;
        this.users = users;
    }

    @Override
    public void execute() {
        for (User user : users) {
            Account account = user.getAccount(commandInput.getAccount());
            if (account != null && user.getEmail().equals(commandInput.getEmail())) {
                Card card = new Card(Utils.generateCardNumber(), "active", isOneTimeCard);
                account.addCard(card);
                TransactionInput input = new TransactionInput.TransactionInputBuilder(
                        commandInput.getCommand(),
                        commandInput.getTimestamp(), "New card created")
                        .setCard(card.getCardNumber())
                        .setCardHolder(user.getEmail())
                        .setAccount(account.getIBan())
                        .build();
                Transaction transaction = TransactionFactory.generateTransaction(input);
                user.addTransaction(transaction);
                account.addTransaction(transaction);
                return;
            }
        }
    }
}
