package org.poo.accounts;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public final class Card {
    private String cardNumber;
    private String status;
    @JsonIgnore
    private boolean isOneTimeCard;

    public Card(final String cardNumber, final String status, final boolean isOneTimeCard) {
        this.cardNumber = cardNumber;
        this.status = status;
        this.isOneTimeCard = isOneTimeCard;
    }
}
