package org.poo.accounts;

import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public abstract class Account {
    @JsonProperty("IBAN")
    protected String IBAN;

    protected double balance;
    protected String currency;
    protected List<Card> cards;

    public Account(String IBAN, double balance, String currency) {
        this.IBAN = IBAN;
        this.balance = balance;
        this.currency = currency;
        cards = new ArrayList<>();
    }

    public void addCard(Card card) {
        cards.add(card);
    }

    public abstract String getType();
}

