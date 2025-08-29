package org.payroc.SettlementCreator.Models;
public class TSYSConstants{
    public static class TSYSTransactionCodes
    {
        public static final String MERCHANT_HEADER = "9107";
        public static final String BATCH_HEADER = "9012";
        public static final String TRANSMISSION_HEADER = "9010";
        public static final String BATCH_TRAILER = "9013";
        public static final String TRANSMISSION_TRAILER = "9011";
        public static final String DEBIT_TRANSACTION = "0101";
        public static final String CREDIT_TRANSACTION = "0106";
        public static final String PINDEBIT_DEBIT_TRANSACTION = "0330";
        public static final String PINDEBIT_CREDIT_TRANSACTION = "0331";
    }
    public static class TSYSRecordIdentifiers
    {
        public static final String DETAIL_RECORD = "DT";
        public static final String BATCH_HEADER = "BH";
        public static final String TRANSMISSION_HEADER = "TH";
        public static final String TRANSMISSION_TRAILER = "TT";
    }
    public static class TSYSNetworkIdentifiers
    {
        public static final String GENERIC_DEBIT = "DB";
        public static final String ELECTRONIC_BENEFITS_TRANSFER = "EB";
    }
}

