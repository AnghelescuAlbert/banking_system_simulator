package org.poo.transactions;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public final class PayOnline extends Transaction {
    @JsonProperty("amount")
    private double realAmount;
    private String commerciant;

    public PayOnline(final TransactionInput input) {
        super(input);
        this.realAmount = input.getRealAmount();
        this.commerciant = input.getCommerciant();

    }
}
