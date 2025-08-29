package org.payroc.SettlementCreator.Models;

public class CardDetails {
    private String cardNumber;
    private String cardType;

    public CardDetails(String cardNumber, CardType cardType){
        setCardNumber( cardNumber );
        setCardType( cardType );
    }

    public void setCardNumber(String cardNumber) {
        if ( cardNumber.length() != 16 ) throw new IllegalArgumentException("CardNumber size has to be 16.");
        this.cardNumber = cardNumber;
    }
    public String getCardNumber() {
        return cardNumber;
    }
    public void setCardType(CardType cardType) {
        this.cardType = cardType.toString();
    }
    public String getCardType() {
        return cardType;
    }
}
