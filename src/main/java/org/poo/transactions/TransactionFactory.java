package org.poo.transactions;

public class TransactionFactory {
    public static Transaction generateTransaction(TransactionInput input) {
        switch(input.getTransactionType()) {
            case "addAccount":
                return new AddAccount(input);
            case "createCard", "deleteCard", "createOneTimeCard":
                return new CreateCard(input);
            case "payOnline":
                return new PayOnline(input);
            case "sendMoney":
                return new SendMoney(input);
            default:
                return new Transaction(input);
        }
    }
}
