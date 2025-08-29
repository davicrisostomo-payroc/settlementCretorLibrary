package org.payroc.SettlementCreator.Models;

public enum CardType {
    MASTERCARD,
    VISA,
    DISCOVER,
    AMEX_OPT_BLUE,
    EBT,
    PINDEBIT,
    OTHER,
    ;

    public char toChar() {
        switch (this) {
            case MASTERCARD:
                return 'M';
            case VISA:
                return 'V';
            case DISCOVER:
                return 'R';
            case AMEX_OPT_BLUE:
                return 'S';
            case EBT:
                return 'E';
            case PINDEBIT:
                return 'P';
            case OTHER:
                return 'O';
            default:
                return ' ';
        }
    }
    @Override
    public String toString() {
        switch (this) {
            case MASTERCARD:
                return "MasterCard";
            case VISA:
                return "Visa";
            case DISCOVER:
                return "Discover";
            case AMEX_OPT_BLUE:
                return "Amex OptBlue";
            case EBT:
                return "EBT";
            case PINDEBIT:
                return "Pin Debit";
            case OTHER:
                return "Other";
            default:
                return null;
        }
    }
    public static CardType getCardType(char type) {
        switch (type) {
            case 'M':
                return MASTERCARD;
            case 'V':
                return VISA;
            case 'R':
                return DISCOVER;
            case 'S':
                return AMEX_OPT_BLUE;
            case 'E':
                return EBT;
            case 'P':
                return PINDEBIT;
            case 'O':
                return OTHER;
            default:
                return null;
        }

    }
    public static CardType getCardType(String type) {
        switch (type.toUpperCase()) {
            case "DEBIT MASTERCARD":
            case "MASTERCARD":
                return MASTERCARD;
            case "VISA":
            case "VISA DEBIT":
                return VISA;
            case "DISCOVER":
                return DISCOVER;
            case "AMEX OPTBLUE":
            case "AMEX":
                return AMEX_OPT_BLUE;
            case "EBT":
                return EBT;
            case "PIN DEBIT":
                return PINDEBIT;
            default:
                return OTHER;
        }
    }
}
