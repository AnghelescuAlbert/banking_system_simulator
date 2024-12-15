package org.poo.accounts;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

/**
 * This class serialize the account to only print the cards which are not blocked for jackson.
 */
public final class CardSerializer extends JsonSerializer<List<Card>> {
    @Override
    public void serialize(final List<Card> cards, final JsonGenerator gen,
                          final SerializerProvider serializers) throws IOException {
        List<Card> filteredCards = cards.stream()
                .filter(card -> !card.getStatus().equals("blocked"))
                        .collect(Collectors.toList());

        gen.writeObject(filteredCards);
    }
}
