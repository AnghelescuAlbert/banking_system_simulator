package org.poo.payments;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Commerciant {
    private String commerciant;
    private double total;

    public Commerciant(String commerciant) {
        this.commerciant = commerciant;
        total = 0;
    }

    public void addToTotal(double amount) {
        total += amount;
    }
}
