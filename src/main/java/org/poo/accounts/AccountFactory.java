package org.poo.accounts;

import java.util.List;

public class AccountFactory {
    public static Account createAccount(String type, String iban, double balance, String currency) {
        return switch (type) {
            case "savings" -> new SavingsAccount(iban, balance, currency);
            case "classic" -> new ClassicAccount(iban, balance, currency);
            default -> throw new IllegalArgumentException("Unknown account type");
        };
    }
}
