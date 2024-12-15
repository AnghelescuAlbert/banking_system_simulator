package org.poo.payments;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public final class Payment {
    private int timestamp;
    private String description;
    private double amount;
    private String commerciant;

    public Payment(final int timestamp, final String description, final double amount,
                   final String commerciant) {
        this.timestamp = timestamp;
        this.description = description;
        this.amount = amount;
        this.commerciant = commerciant;
    }
}
