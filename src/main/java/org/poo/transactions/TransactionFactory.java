package org.poo.transactions;

public final class TransactionFactory {
    private TransactionFactory() {

    }

    /**
     *
     * @param input
     * @return
     */
    public static Transaction generateTransaction(final TransactionInput input) {
        return switch (input.getTransactionType()) {
            case "addAccount" -> new AddAccount(input);
            case "createCard", "deleteCard", "createOneTimeCard" -> new CreateCard(input);
            case "payOnline" -> new PayOnline(input);
            case "sendMoney" -> new SendMoney(input);
            case "splitPayment" -> new SplitPayment(input);
            case "splitPaymentError" -> new SplitPaymentError(input);
            default -> new Transaction(input);
        };
    }
}
