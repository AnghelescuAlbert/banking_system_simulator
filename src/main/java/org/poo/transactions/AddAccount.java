package org.poo.transactions;


import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public final class AddAccount extends Transaction {

    public AddAccount(final TransactionInput input) {
        super(input);

    }
}
