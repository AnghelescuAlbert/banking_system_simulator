package org.poo.payments;

import lombok.Data;
import lombok.NoArgsConstructor;

/*
  "command" : "spendingsReport",
  "output" : {
    "IBAN" : "RO58POOB7344468893732422",
    "balance" : 20413.4,
    "currency" : "RON",
    "transactions" : [ {
      "timestamp" : 11,
      "description" : "Card payment",
      "amount" : 16.0,
      "commerciant" : "eMAG"
    }, {
      "timestamp" : 12,
      "description" : "Card payment",
      "amount" : 1218.0,
      "commerciant" : "Zara Home"
    }, {
      "timestamp" : 18,
      "description" : "Card payment",
      "amount" : 1457.4,
      "commerciant" : "Debt Collector"
    }, {
      "timestamp" : 26,
      "description" : "Card payment",
      "amount" : 1264.2,
      "commerciant" : "H&M"
    } ],
    "commerciants" : [ {
      "commerciant" : "Debt Collector",
      "total" : 1457.4
    }, {
      "commerciant" : "H&M",
      "total" : 1264.2
    }, {
      "commerciant" : "Zara Home",
      "total" : 1218.0
    }, {
      "commerciant" : "eMAG",
      "total" : 16.0
    } ]
  },
  "timestamp" : 39
 */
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
