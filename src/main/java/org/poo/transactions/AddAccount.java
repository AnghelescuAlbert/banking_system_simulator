package org.poo.transactions;


import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class AddAccount extends Transaction {

    public AddAccount(TransactionInput input) {
        super(input);

    }
}
