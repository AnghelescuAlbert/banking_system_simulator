package org.poo.transactions;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public final class SplitPayment extends Transaction {
    private String currency;
    @JsonProperty("amount")
    private double realAmount;
    private List<String> involvedAccounts;

    public SplitPayment(final TransactionInput input) {
        super(input);
        this.currency= input.getCurrency();
        realAmount = input.getRealAmount();
        involvedAccounts = input.getInvolvedAccounts();
    }
}
