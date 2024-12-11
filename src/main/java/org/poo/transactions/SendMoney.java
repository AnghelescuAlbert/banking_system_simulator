package org.poo.transactions;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.poo.fileio.CommandInput;

@Data
@NoArgsConstructor
public class SendMoney extends Transaction {
    private String receiverIBAN;
    private String senderIBAN;
    private String amount;
    private String transferType;

    public SendMoney(TransactionInput input) {
        super(input);
        receiverIBAN = input.getReceiverIBAN();
        senderIBAN = input.getSenderIBAN();
        amount = input.getAmount();
        transferType = input.getTransferType();
    }
}
