package org.payroc.SettlementCreator.FDC.Models;

import org.payroc.SettlementCreator.Annotations.FieldAlign.AlignMode;
import org.payroc.SettlementCreator.Annotations.FieldAlign.FieldAlign;
import org.payroc.SettlementCreator.Models.FDCTransactionData;

public class OmahaAuthSettleDetailRecordRow {
    @FieldAlign(2)
    public String recordId ;
    @FieldAlign(value = 16, alignMode = AlignMode.RIGHT)
    public String merchantId ;
    @FieldAlign(6)
    public String authDate ;
    @FieldAlign(6)
    public String authTime ;
    @FieldAlign(1)
    public String transactionTypeCode ;//1 for sale 2 for refund
    @FieldAlign(1)
    public String transactionStatusCode ;
    @FieldAlign(value = 19, alignMode = AlignMode.RIGHT)
    public String humanReadableCardNum ;
    //FieldAlign(16)
    public String encryptedCardNum ;
    @FieldAlign(4)
    public String cardTypeCode ;
    @FieldAlign(1)
    public String pinDebitIndicator ;
    @FieldAlign(4)
    public String cardExpDate ;
    @FieldAlign(value = 15, padChar = '0')
    public String captureAmount ;
    @FieldAlign(15)
    public String cashBackAmount ;
    @FieldAlign(value = 3, alignMode = AlignMode.RIGHT)
    public String originalAuthCode ;
    @FieldAlign(value = 15, padChar = '0')
    public String authAmount ;
    @FieldAlign(6)
    public String authCode ;
    @FieldAlign(1)
    public String batchNum ;
    @FieldAlign(3)
    public String sequenceNum ;
    @FieldAlign(1)
    public String revisionCode ;
    @FieldAlign(1)
    public String filler1 ;
    @FieldAlign(15)
    public String transId ; //This is only used for Visa, Amex and Discover
    @FieldAlign(9)
    public String bankNetRefNum ;
    @FieldAlign(2)
    public String cardEntryMethodCode ;
    @FieldAlign(1)
    public String captureMethodCode ;
    @FieldAlign(1)
    public String avsResponseCode ;
    @FieldAlign(1)
    public String cvv2Code ;//1 when it's present
    @FieldAlign(1)
    public String cvv2ResponseCode ;//sent if cvv2Code is 1
    @FieldAlign(4)
    public String terminalId ;
    @FieldAlign(2)
    public String authSourceCode ;//optional
    @FieldAlign(6)
    public String prevTransactionDate ;
    @FieldAlign(6)
    public String prevTransactionTime ;
    @FieldAlign(16)
    public String traceId ;
    @FieldAlign(1)
    public String offlineIndicator ;

    public static OmahaAuthSettleDetailRecordRow Create(FDCTransactionData transaction)
    {
        OmahaAuthSettleDetailRecordRow record = new OmahaAuthSettleDetailRecordRow();
        //record.sequenceNum = transaction.sequenceNumber;
        //record.authAmount = transaction.authorizationAmount.ToString();
        //record.authDate =  transaction.transactionDate.ToString("yyMMdd");
        //record.authDate =  transaction.authDate;
        record.authTime = transaction.authTime;
        record.avsResponseCode = transaction.avsResponseCode;
        record.cvv2Code = transaction.cvv2Code;
        record.bankNetRefNum = transaction.bankNetRefNum;
        record.authDate = transaction.authDate;
        record.authCode = transaction.authCode;
        record.batchNum = transaction.batchNum;
        record.sequenceNum = " 00";
        record.captureAmount = transaction.captureAmount;
        record.captureMethodCode = "H";
        record.cardEntryMethodCode = transaction.cardEntryMethodCode;
        record.cardExpDate = transaction.cardExpDate;
        record.cardTypeCode = transaction.cardTypeCode;
        record.cashBackAmount = transaction.cashBackAmount;
        record.cvv2ResponseCode = transaction.cvv2ResponseCode;
        record.terminalId = transaction.terminalId;
        record.authSourceCode = transaction.authSourceCode;
        record.humanReadableCardNum = transaction.humanReadableCardNum;
        record.merchantId = transaction.merchantId;
        record.offlineIndicator = transaction.offlineIndicator;
        record.originalAuthCode = transaction.originalAuthCode;
        record.authAmount = transaction.authAmount;
        record.pinDebitIndicator = "Y";
        record.prevTransactionDate = transaction.prevTransactionDate;
        record.prevTransactionTime = transaction.prevTransactionTime;
        record.recordId = "DE";
        record.revisionCode = transaction.revisionCode;
        record.transId = "000000000000000";
        record.traceId = transaction.traceId;
        //TransId = transaction.transactionIdentifier;
        record.transactionStatusCode = transaction.transactionStatusCode;
        record.transactionTypeCode = transaction.transactionTypeCode;
        return record;
    }
}
