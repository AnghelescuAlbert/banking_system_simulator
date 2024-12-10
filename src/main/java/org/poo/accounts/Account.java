package org.poo.accounts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.poo.payments.*;

import com.fasterxml.jackson.annotation.JsonIgnore;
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
    @JsonIgnore
    protected List<Payment> paymentHistory;

    @JsonIgnore
    protected double minBalance;

    public Account(String IBAN, double balance, String currency) {
        this.IBAN = IBAN;
        this.balance = balance;
        this.currency = currency;
        cards = new ArrayList<>();
        this.minBalance = 0;
        paymentHistory = new ArrayList<>();
    }

    public void addPayment(int timestamp, String description, double amount, String commerciant) {
        paymentHistory.add(new Payment(timestamp, description, amount, commerciant));
    }

    public void addBalance(double amount) {
        balance += amount;
    }

    public void addCard(Card card) {
        cards.add(card);
    }

    public boolean removeCard(String cardNumber) {
        for (Card card : cards) {
            if (card.getCardNumber().equals(cardNumber)) {
                return cards.remove(card);
            }
        }
        return false;
    }

    public abstract String getType();
}

