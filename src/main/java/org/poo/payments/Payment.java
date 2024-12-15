package org.poo.payments;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Payment {
    private int timestamp;
    private String description;
    private double amount;
    private String commerciant;

    public Payment(int timestamp, String description, double amount, String commerciant) {
        this.timestamp = timestamp;
        this.description = description;
        this.amount = amount;
        this.commerciant = commerciant;
    }
}
