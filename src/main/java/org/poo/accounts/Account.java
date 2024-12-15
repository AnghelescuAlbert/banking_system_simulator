package org.poo.accounts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.poo.payments.Payment;
import org.poo.transactions.Transaction;

@Data
@NoArgsConstructor
public abstract class Account {
    @JsonProperty("IBAN")
    protected String iBan;

    protected double balance;
    protected String currency;
    @JsonSerialize(using = CardSerializer.class)
    protected List<Card> cards;
    @JsonIgnore
    protected List<Transaction> transactions;
    @JsonIgnore
    protected List<Payment> paymentHistory;
    @JsonIgnore
    protected HashMap<String, String> ibanToAlias;
    @JsonIgnore
    protected double minBalance;

    public Account(final String iBan, final double balance,
                   final String currency) {
        this.iBan = iBan;
        this.balance = balance;
        this.currency = currency;
        cards = new ArrayList<>();
        this.minBalance = 0;
        paymentHistory = new ArrayList<>();
        ibanToAlias = new HashMap<>();
        transactions = new ArrayList<>();
    }

    /**
     *
     * @param timestamp
     * @param description
     * @param amount
     * @param commerciant
     */
    public final void addPayment(final int timestamp, final String description,
                           final double amount, final String commerciant) {
        paymentHistory.add(new Payment(timestamp, description, amount, commerciant));
    }

    /**
     *
     * @param amount
     */
    public final void addBalance(final double amount) {
        balance += amount;
    }

    /**
     *
     * @param card
     */
    public final void addCard(final Card card) {
        cards.add(card);
    }

    /**
     *
     * @param transaction
     */
    public final void addTransaction(final Transaction transaction) {
        transactions.add(transaction);
    }

    /**
     *
     * @param cardNumber
     * @return
     */
    public final boolean removeCard(final String cardNumber) {
        for (Card card : cards) {
            if (card.getCardNumber().equals(cardNumber)) {
                return cards.remove(card);
            }
        }
        return false;
    }

    /**
     *
     * @param iBan
     * @param alias
     */
    public final void setAlias(final String iBan, final String alias) {
        ibanToAlias.put(iBan, alias);
    }

    /**
     *
     * @return the type of the account
     */
    public abstract String getType();
}

