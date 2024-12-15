package org.poo.accounts;


public final class SavingsAccount extends Account {
    public SavingsAccount(final String iban, final double balance, final String currency) {
        super(iban, balance, currency);
    }

    @Override
    public String getType() {
        return "savings";
    }
}
