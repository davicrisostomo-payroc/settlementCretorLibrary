package org.payroc.SettlementCreator.Models;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder(access = AccessLevel.PUBLIC)
    public class CardInterchange {
    public char type;
    public List<String> interchanges;

    public CardType getCardType() {
        return CardType.getCardType(type);
    }

    public static CardInterchange.CardInterchangeBuilder builder() {
        return new CardInterchange.CardInterchangeBuilder();
    }
}
