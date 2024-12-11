package org.poo.transactions;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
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
