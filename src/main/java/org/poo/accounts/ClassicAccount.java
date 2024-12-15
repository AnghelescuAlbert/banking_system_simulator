package org.poo.accounts;

public final class ClassicAccount extends Account {
    public ClassicAccount(final String iban, final double balance, final String currency) {
        super(iban, balance, currency);
    }

    @Override
    public String getType() {
        return "classic";
    }
}
