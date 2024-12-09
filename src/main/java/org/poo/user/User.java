package org.poo.user;

import java.util.ArrayList;
import java.util.List;
import org.poo.accounts.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class User {
    private String firstName;
    private String lastName;
    private String email;
    private List<Account> accounts;

    public void addAccount(Account account) {
        accounts.add(account);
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
    }

}
