package org.poo.transactions;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public final class SendMoney extends Transaction {
    private String receiverIBAN;
    private String senderIBAN;
    private String amount;
    private String transferType;

    public SendMoney(final TransactionInput input) {
        super(input);
        receiverIBAN = input.getReceiverIBAN();
        senderIBAN = input.getSenderIBAN();
        amount = input.getAmount();
        transferType = input.getTransferType();
    }
}
