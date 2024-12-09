package org.poo.accounts;

import java.util.List;
import java.util.ArrayList;

public class ClassicAccount extends Account {
    public ClassicAccount(String iban, double balance, String currency) {
        super(iban, balance, currency);
    }

    @Override
    public String getType() {
        return "classic";
    }
}
