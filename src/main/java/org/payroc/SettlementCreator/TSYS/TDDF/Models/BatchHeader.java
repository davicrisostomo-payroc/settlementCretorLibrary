package org.payroc.SettlementCreator.TSYS.TDDF.Models;

import org.payroc.SettlementCreator.Annotations.FieldAlign.AlignMode;
import org.payroc.SettlementCreator.Annotations.FieldAlign.FieldAlign;
import org.payroc.SettlementCreator.Models.TSYSConstants;
import lombok.Data;
import lombok.NonNull;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Data
public class BatchHeader {
    @FieldAlign(value = 7, padChar = '0')
    public Integer sequenceAreaNumber;
    @FieldAlign(6)
    public Integer entryRunNumber;
    @FieldAlign(4)
    public Integer sequenceNumberWithinEntryRun;
    @FieldAlign(2)
    public String recordIdentifier = TSYSConstants.TSYSRecordIdentifiers.BATCH_HEADER;
    @FieldAlign(4)
    public String bankNumber;
    @FieldAlign(16)
    public Long merchantAccountNumber;
    @FieldAlign(6)
    public Integer associationNumber;
    @FieldAlign(6)
    public Integer groupNumber;
    @NonNull
    @FieldAlign(4)
    public Integer transactionCode = 0;
    @FieldAlign(8)
    public String batchDate;
    @FieldAlign(5)
    public Integer batchJulianDate;
    @FieldAlign(15)
    public String netDeposit;
    @FieldAlign(4)
    public String rejectReason;
    @FieldAlign(value = 16, alignMode = AlignMode.RIGHT)
    public String merchantReferenceNumber;
    @FieldAlign(1)
    private char batchHeaderCarryIndicator = 'F';
    @FieldAlign(6)
    public Integer secondAssociationNumber;
    @FieldAlign(4)
    public Integer merchantBankNumber;
    @FieldAlign(1)
    public String debitCreditIndicator;
    @FieldAlign(8)
    public String ACHPostingDate;
    @FieldAlign(577)
    public String reservedForFutureUse;

    public void setBatchHeaderCarryIndicator(boolean indicator){
        this.batchHeaderCarryIndicator = indicator ? 'T' : 'F';
    }
    public boolean getBatchHeaderCarryIndicator(){
        return this.batchHeaderCarryIndicator == 'T';
    }

    public static BatchHeader create(int sequenceAreaNumber, String merchantId, long netDeposit, LocalDate batchDate) {
        BatchHeader batchHeader =  new BatchHeader();
        batchHeader.sequenceAreaNumber = sequenceAreaNumber;
        batchHeader.merchantReferenceNumber = merchantId;
        batchHeader.batchDate = batchDate.format(DateTimeFormatter.ofPattern("MMddyyyy"));
        batchHeader.ACHPostingDate = batchDate.format(DateTimeFormatter.ofPattern("MMddyyyy"));
        batchHeader.debitCreditIndicator = "D";
        batchHeader.netDeposit = String.format("%014d", netDeposit);
        return batchHeader;
    };
}
