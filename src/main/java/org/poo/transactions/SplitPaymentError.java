package org.poo.transactions;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public final class SplitPaymentError extends Transaction {
    @JsonProperty("amount")
    private double realAmount;
    private List<String> involvedAccounts;
    private String currency;
    private String error;

    public SplitPaymentError(final TransactionInput input) {
        super(input);
        involvedAccounts = input.getInvolvedAccounts();
        currency = input.getCurrency();
        realAmount = input.getRealAmount();
        error = input.getError();
    }
}
