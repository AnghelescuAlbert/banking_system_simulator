package org.poo.accounts;

public final class AccountFactory {
    private AccountFactory() {

    }

    /**
     *
     * @param type type of the account
     * @param iban the iban
     * @param balance the balance
     * @param currency the currency
     * @return the account
     */
    public static Account createAccount(final String type, final String iban,
                                        final double balance, final String currency) {
        return switch (type) {
            case "savings" -> new SavingsAccount(iban, balance, currency);
            case "classic" -> new ClassicAccount(iban, balance, currency);
            default -> throw new IllegalArgumentException("Unknown account type");
        };
    }
}
