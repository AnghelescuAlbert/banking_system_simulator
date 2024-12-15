package org.poo.user;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.accounts.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.poo.transactions.Transaction;
import org.poo.transactions.TransactionFactory;
import org.poo.transactions.TransactionInput;

@Data
@NoArgsConstructor
public class User {
    private String firstName;
    private String lastName;
    private String email;
    private List<Account> accounts;
    @JsonIgnore
    private List<Transaction> transactions;

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public boolean removeAccount(String IBAN, int timestamp) {
        for (Account account : accounts) {
            if (account.getIBAN().equals(IBAN)) {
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

    public Account getAccount(String IBAN) {
        for (Account account : accounts) {
            if (account.getIBAN().equals(IBAN)) {
                return account;
            }
        }
        return null;
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public static class UserBuilder {
        private String firstName;
        private String lastName;
        private String email;
        private List<Account> accounts = new ArrayList<>();

        public UserBuilder(String lastName, String firstName, String email) {
            this.lastName = lastName;
            this.firstName = firstName;
            this.email = email;
        }

        public UserBuilder setAccounts(List<Account> accounts) {
            this.accounts = accounts;
            return this;
        }

        public User build() {
            return new User(this);
        }
    }

    private User(UserBuilder builder) {
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.email = builder.email;
        this.accounts = builder.accounts;
        this.transactions = new ArrayList<>();
    }

}
