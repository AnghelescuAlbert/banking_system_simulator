package org.poo.transactions;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Data
@NoArgsConstructor

public class TransactionInput {
    private String transactionType;
    private int timestamp;
    private String description;
    private String senderIBAN;
    private String receiverIBAN;
    private String amount;
    private double realAmount;
    private String transferType;
    private String card;
    private String cardHolder;
    private String account;
    private String commerciant;
    private String currency;
    private List<String> involvedAccounts;
    private String error;

    public static class TransactionInputBuilder {
        private String transactionType;
        private int timestamp;
        private String description;
        private String senderIBAN;
        private String receiverIBAN;
        private String amount;
        private double realAmount;
        private String transferType;
        private String card;
        private String cardHolder;
        private String account;
        private String commerciant;
        private String currency;
        private List<String> involvedAccounts;
        private String error;

        public TransactionInputBuilder(String transactionType, int timestamp, String description) {
            this.transactionType = transactionType;
            this.timestamp = timestamp;
            this.description = description;
        }

        public TransactionInputBuilder setError(String error) {
            this.error = error;
            return this;
        }

        public TransactionInputBuilder setInvolvedAccounts(List<String> involvedAccounts) {
            this.involvedAccounts = involvedAccounts;
            return this;
        }

        public TransactionInputBuilder setCurrency(String currency) {
            this.currency = currency;
            return this;
        }

        public TransactionInputBuilder setSenderIBAN(String senderIBAN) {
            this.senderIBAN = senderIBAN;
            return this;
        }

        public TransactionInputBuilder setReceiverIBAN(String receiverIBAN) {
            this.receiverIBAN = receiverIBAN;
            return this;
        }

        public TransactionInputBuilder setAmount(String amount) {
            this.amount = amount;
            return this;
        }

        public TransactionInputBuilder setTransferType(String transferType) {
            this.transferType = transferType;
            return this;
        }

        public TransactionInputBuilder setCardHolder(String cardHolder) {
            this.cardHolder = cardHolder;
            return this;
        }

        public TransactionInputBuilder setAccount(String account) {
            this.account = account;
            return this;
        }

        public TransactionInputBuilder setCard(String card) {
            this.card = card;
            return this;
        }

        public TransactionInputBuilder setCommerciant(String commerciant) {
            this.commerciant = commerciant;
            return this;
        }

        public TransactionInputBuilder setRealAmount(double realAmount) {
            this.realAmount = realAmount;
            return this;
        }

        public TransactionInput build() {
            return new TransactionInput(this);
        }
    }

    private TransactionInput(TransactionInputBuilder builder) {
        this.transactionType = builder.transactionType;
        this.timestamp = builder.timestamp;
        this.description = builder.description;
        this.senderIBAN = builder.senderIBAN;
        this.receiverIBAN = builder.receiverIBAN;
        this.amount = builder.amount;
        this.realAmount = builder.realAmount;
        this.transferType = builder.transferType;
        this.card = builder.card;
        this.cardHolder = builder.cardHolder;
        this.account = builder.account;
        this.commerciant = builder.commerciant;
        this.currency = builder.currency;
        this.involvedAccounts = builder.involvedAccounts;
        this.error = builder.error;
    }
}
