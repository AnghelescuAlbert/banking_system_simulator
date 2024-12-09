package org.poo.generator;

import java.util.List;
import org.poo.accounts.*;
import org.poo.user.*;

public class Generator {
    public static Account generateAccount(String accountType, String iban, double balance, String currency) {
        return AccountFactory.createAccount(accountType, iban, balance, currency);
    }

    public static User generateUser(String firstName, String lastName, String email) {
        return new User.UserBuilder(lastName, firstName, email)
                .build();
    }
}
