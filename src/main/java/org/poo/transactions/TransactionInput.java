package org.poo.transactions;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor

public final class TransactionInput {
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

    public final static class TransactionInputBuilder {
        private final String transactionType;
        private final int timestamp;
        private final String description;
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

        public TransactionInputBuilder(final String transactionType, final int timestamp,
                                       final String description) {
            this.transactionType = transactionType;
            this.timestamp = timestamp;
            this.description = description;
        }

        /**
         *
         * @param error
         * @return
         */
        public TransactionInputBuilder setError(final String error) {
            this.error = error;
            return this;
        }

        /**
         *
         * @param involvedAccounts
         * @return
         */
        public TransactionInputBuilder setInvolvedAccounts(final List<String> involvedAccounts) {
            this.involvedAccounts = involvedAccounts;
            return this;
        }

        /**
         *
         * @param currency
         * @return
         */
        public TransactionInputBuilder setCurrency(final String currency) {
            this.currency = currency;
            return this;
        }

        /**
         *
         * @param senderIBAN
         * @return
         */
        public TransactionInputBuilder setSenderIBAN(final String senderIBAN) {
            this.senderIBAN = senderIBAN;
            return this;
        }

        /**
         *
         * @param receiverIBAN
         * @return
         */
        public TransactionInputBuilder setReceiverIBAN(final String receiverIBAN) {
            this.receiverIBAN = receiverIBAN;
            return this;
        }

        /**
         *
         * @param amount
         * @return
         */
        public TransactionInputBuilder setAmount(final String amount) {
            this.amount = amount;
            return this;
        }

        /**
         *
         * @param transferType
         * @return
         */
        public TransactionInputBuilder setTransferType(final String transferType) {
            this.transferType = transferType;
            return this;
        }

        /**
         *
         * @param cardHolder
         * @return
         */
        public TransactionInputBuilder setCardHolder(final String cardHolder) {
            this.cardHolder = cardHolder;
            return this;
        }

        /**
         *
         * @param account
         * @return
         */
        public TransactionInputBuilder setAccount(final String account) {
            this.account = account;
            return this;
        }

        /**
         *
         * @param card
         * @return
         */
        public TransactionInputBuilder setCard(final String card) {
            this.card = card;
            return this;
        }

        /**
         *
         * @param commerciant
         * @return
         */
        public TransactionInputBuilder setCommerciant(final String commerciant) {
            this.commerciant = commerciant;
            return this;
        }

        /**
         *
         * @param realAmount
         * @return
         */
        public TransactionInputBuilder setRealAmount(final double realAmount) {
            this.realAmount = realAmount;
            return this;
        }

        /**
         *
         * @return
         */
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
