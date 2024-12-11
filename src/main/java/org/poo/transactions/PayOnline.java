package org.poo.transactions;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PayOnline extends Transaction {
    @JsonProperty("amount")
    private double realAmount;
    private String commerciant;

    public PayOnline(TransactionInput input) {
        super(input);
        this.realAmount = input.getRealAmount();
        this.commerciant = input.getCommerciant();

    }
}
