package org.payroc.SettlementCreator.Helpers;

public class NumbersExtensions {
    //Net Amount of Batch Conversion
    //See page 20 of the D256 spec
    public static String netAmountOfBatchToString(long netAmount)
    {
        String amountString = String.valueOf(netAmount);

        if (netAmount >= 0)
        {
            return amountString;
        }

        char lastChar = amountString.charAt(amountString.length() - 1);
        char negativeLastChar = ' ';
        switch (lastChar)
        {
            case '0':
                negativeLastChar = '}';
                break;
            case '1':
                negativeLastChar = 'J';
                break;
            case '2':
                negativeLastChar = 'K';
                break;
            case '3':
                negativeLastChar = 'L';
                break;
            case '4':
                negativeLastChar = 'M';
                break;
            case '5':
                negativeLastChar = 'N';
                break;
            case '6':
                negativeLastChar = 'O';
                break;
            case '7':
                negativeLastChar = 'P';
                break;
            case '8':
                negativeLastChar = 'Q';
                break;
            case '9':
                negativeLastChar = 'R';
                break;
        }

        String amountWithoutFirstAndLastChars = amountString.substring(1, amountString.length() - 1);

        return amountWithoutFirstAndLastChars + negativeLastChar;
    }
}
