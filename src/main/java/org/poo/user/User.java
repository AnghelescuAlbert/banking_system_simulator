package org.poo.user;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.poo.accounts.Account;
import org.poo.transactions.Transaction;
import org.poo.transactions.TransactionFactory;
import org.poo.transactions.TransactionInput;

@Data
@NoArgsConstructor
public final class User {
    private String firstName;
    private String lastName;
    private String email;
    private List<Account> accounts;
    @JsonIgnore
    private List<Transaction> transactions;

    /**
     *
     * @param account
     */
    public void addAccount(final Account account) {
        accounts.add(account);
    }

    /**
     *
     * @param IBAN
     * @param timestamp
     * @return
     */
    public boolean removeAccount(final String IBAN, final int timestamp) {
        for (Account account : accounts) {
            if (account.getIBan().equals(IBAN)) {
                if (account.getBalance() != 0) {
                    String description = "Account couldn't be deleted - there are funds remaining";
                    TransactionInput input = new TransactionInput.TransactionInputBuilder
                            ("transaction", timestamp, description).build();
                    transactions.add(TransactionFactory.generateTransaction(input));
                    return false;
                }
                return accounts.remove(account);
            }
        }
        return false;
    }

    /**
     *
     * @param IBAN
     * @return
     */
    public Account getAccount(final String IBAN) {
        for (Account account : accounts) {
            if (account.getIBan().equals(IBAN)) {
                return account;
            }
        }
        return null;
    }

    /**
     *
     * @param transaction
     */
    public void addTransaction(final Transaction transaction) {
        transactions.add(transaction);
    }


    public final static class UserBuilder {
        private final String firstName;
        private final String lastName;
        private final String email;
        private List<Account> accounts = new ArrayList<>();

        public UserBuilder(final String lastName, final String firstName,
                           final String email) {
            this.lastName = lastName;
            this.firstName = firstName;
            this.email = email;
        }

        public UserBuilder setAccounts(final List<Account> accounts) {
            this.accounts = accounts;
            return this;
        }

        public User build() {
            return new User(this);
        }
    }

    private User(final UserBuilder builder) {
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.email = builder.email;
        this.accounts = builder.accounts;
        this.transactions = new ArrayList<>();
    }

}
