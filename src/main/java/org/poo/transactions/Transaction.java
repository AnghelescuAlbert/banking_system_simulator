package org.poo.transactions;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Transaction {
    @JsonIgnore
    private String transactionType;
    private String description;
    private int timestamp;

    public Transaction(TransactionInput input) {
        this.transactionType = input.getTransactionType();
        this.description = input.getDescription();
        this.timestamp = input.getTimestamp();
    }
}
