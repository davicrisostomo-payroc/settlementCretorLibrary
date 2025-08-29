package org.payroc.SettlementCreator.Models;

public abstract class TSYSBaseRecord {
    private static final String className = "org.payroc.SettlementCreator.Models.TSYSBaseRecord";
    public String getTransactionCode(boolean isReversal, CardType cardType)
    {
        switch (cardType)
        {
            case PINDEBIT:
                return isReversal ? TSYSConstants.TSYSTransactionCodes.PINDEBIT_CREDIT_TRANSACTION :
                        TSYSConstants.TSYSTransactionCodes.PINDEBIT_DEBIT_TRANSACTION;
            default:
                return isReversal ? TSYSConstants.TSYSTransactionCodes.CREDIT_TRANSACTION :
                        TSYSConstants.TSYSTransactionCodes.DEBIT_TRANSACTION;
        }
    }
    public String getNetworkIdentifier(CardType cardType)
    {
        switch (cardType)
        {
            case EBT:
                return TSYSConstants.TSYSNetworkIdentifiers.ELECTRONIC_BENEFITS_TRANSFER;
            case PINDEBIT:
                return TSYSConstants.TSYSNetworkIdentifiers.GENERIC_DEBIT;
            default:
                return "";
        }
    }
    public static <T extends TSYSBaseRecord> T getInstance(Class<T> tClass, TSYSTransactionData transaction,
                                                           int sequenceNumber) throws Exception {
        try {
            TSYSBaseRecord baseRecord = tClass.getDeclaredConstructor().newInstance();
            return (T)baseRecord.initialize(transaction, sequenceNumber);
        } catch (Exception e) {
            throw new RuntimeException("Exception on method "+ className + ".getInstance(Class<T> tClass,"+
                    "TSYSTransactionData transaction, int sequenceNumber);\n"+ e);
        }
    }
    public abstract TSYSBaseRecord initialize(TSYSTransactionData transaction, int sequenceNumber);
}
