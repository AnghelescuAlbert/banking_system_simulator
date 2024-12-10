package org.poo.transactions;

public class TransactionFactory {
    public static Transaction generateTransaction(TransactionInput input) {
        switch(input.getTransactionType()) {
            case "addAccount":
                return new AddAccount(input);
            case "createCard":
                return new CreateCard(input);
            default:
                return new Transaction(input);
        }
    }
}
