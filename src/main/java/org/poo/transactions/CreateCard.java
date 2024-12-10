package org.poo.transactions;

public class CreateCard extends Transaction {
    private String card;
    private String cardHolder;
    private String account;

    public CreateCard(TransactionInput input) {
        super(input);
        card = input.getCard();
        cardHolder = input.getCardHolder();
        account = input.getAccount();
    }
}
