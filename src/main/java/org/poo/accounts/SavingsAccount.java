package org.poo.accounts;

import java.util.List;

public class SavingsAccount extends Account {
    public SavingsAccount(String iban, double balance, String currency) {
        super(iban, balance, currency);
    }

    @Override
    public String getType() {
        return "savings";
    }
}
