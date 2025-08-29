package org.payroc.SettlementCreator.FDC.Models;

import org.payroc.SettlementCreator.Annotations.FieldAlign.AlignMode;
import org.payroc.SettlementCreator.Annotations.FieldAlign.FieldAlign;
import org.payroc.SettlementCreator.Models.FDCTransactionData;

public class AuthSettleDetailRecordRow {
    @FieldAlign(2)
    public String recordId ;
    @FieldAlign(value = 20, alignMode = AlignMode.RIGHT)
    public String merchantId ;
    @FieldAlign(8)
    public String authDate ;
    @FieldAlign(6)
    public String authTime ;
    @FieldAlign(value = 6, alignMode = AlignMode.RIGHT)
    public String transactionTypeCode ;
    @FieldAlign(value = 3, alignMode = AlignMode.RIGHT)
    public String transactionStatusCode ;
    @FieldAlign(16)
    public String humanReadableCardNum ;
    @FieldAlign(16)
    public String encryptedCardNum ;
    @FieldAlign(value = 6, alignMode = AlignMode.RIGHT)
    public String cardTypeCode ;
    @FieldAlign(1)
    public String pinDebitIndicator ;
    @FieldAlign(4)
    public String cardExpDate ;
    @FieldAlign(value = 15, alignMode = AlignMode.RIGHT)
    public String captureAmount ;
    @FieldAlign(15)
    public String cashBackAmount ;
    @FieldAlign(4)
    public String originalAuthCode ;
    @FieldAlign(value = 15, alignMode = AlignMode.RIGHT)
    public String authAmount ;
    @FieldAlign(6)
    public String authCode ;
    @FieldAlign(11)
    public String batchNum ;
    @FieldAlign(10)
    public String sequenceNum ;
    @FieldAlign(1)
    public String revisionCode ;
    @FieldAlign(15)
    public String transId ;
    @FieldAlign(9)
    public String bankNetRefNum ;
    @FieldAlign(value = 3, alignMode = AlignMode.RIGHT)
    public String cardEntryMethodCode ;
    @FieldAlign(1)
    public String captureMethodCode ;
    @FieldAlign(value = 2, alignMode = AlignMode.RIGHT)
    public String avsResponseCode ;
    @FieldAlign(1)
    public String cvv2Code ;
    @FieldAlign(1)
    public String cvv2ResponseCode ;
    @FieldAlign(value = 8, alignMode = AlignMode.RIGHT)
    public String terminalId ;
    @FieldAlign(value = 2, alignMode = AlignMode.RIGHT)
    public String authSourceCode ;
    @FieldAlign(6)
    public String prevTransactionDate ;
    @FieldAlign(6)
    public String prevTransactionTime ;
    @FieldAlign(value = 26, alignMode = AlignMode.RIGHT)
    public String traceId ;
    @FieldAlign(1)
    public String offlineIndicator ;
    @FieldAlign(1)
    public String deleted ;

    public static AuthSettleDetailRecordRow create(FDCTransactionData transaction)
    {
        AuthSettleDetailRecordRow record = new AuthSettleDetailRecordRow();
        record.recordId = transaction.recordId;
        record.merchantId = transaction.merchantId;
        record.authDate = transaction.authDate;
        record.authTime = transaction.authTime;
        record.transactionTypeCode = transaction.transactionTypeCode;
        record.transactionStatusCode = transaction.transactionStatusCode;
        record.humanReadableCardNum = transaction.humanReadableCardNum;
        record.encryptedCardNum = transaction.encryptedCardNum;
        record.cardTypeCode = transaction.cardTypeCode;
        record.pinDebitIndicator = transaction.pinDebitIndicator;
        record.cardExpDate = transaction.cardExpDate;
        record.captureAmount = transaction.captureAmount;
        record.cashBackAmount = transaction.cashBackAmount;
        record.originalAuthCode = transaction.originalAuthCode;
        record.authAmount = transaction.authAmount;
        record.authCode = transaction.authCode;
        record.batchNum = transaction.batchNum;
        record.revisionCode = transaction.revisionCode;
        record.transId = transaction.transId;
        record.bankNetRefNum = transaction.bankNetRefNum;
        record.cardEntryMethodCode = transaction.cardEntryMethodCode;
        record.captureMethodCode = transaction.captureMethodCode;
        record.avsResponseCode = transaction.avsResponseCode;
        record.cvv2Code = transaction.cvv2Code;
        record.cvv2ResponseCode = transaction.cvv2ResponseCode;
        record.sequenceNum = transaction.sequenceNum;
        record.terminalId = transaction.terminalId;
        record.authSourceCode = transaction.authSourceCode;
        record.prevTransactionDate = transaction.prevTransactionDate;
        record.prevTransactionTime = transaction.prevTransactionTime;
        record.traceId = transaction.traceId;
        record.offlineIndicator = transaction.offlineIndicator;
        record.deleted = transaction.deleted;
        return record;
    }
}
