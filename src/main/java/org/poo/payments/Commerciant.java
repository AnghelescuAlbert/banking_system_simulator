package org.poo.payments;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public final class Commerciant {
    private String commerciant;
    private double total;

    public Commerciant(final String commerciant) {
        this.commerciant = commerciant;
        total = 0;
    }

    /**
     *
     * @param amount the amount
     */
    public void addToTotal(final double amount) {
        total += amount;
    }
}
