package org.payroc.SettlementCreator.TSYS.DDF.Models;

import org.payroc.SettlementCreator.Annotations.FieldAlign.AlignMode;
import org.payroc.SettlementCreator.Annotations.FieldAlign.FieldAlign;
import org.payroc.SettlementCreator.Models.TSYSConstants;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@RequiredArgsConstructor
public class BatchHeader {
    @NonNull
    @FieldAlign(value = 7, padChar = '0')
    public Integer sequenceNumber;
    @FieldAlign(6)
    public String entryRunNumber;
    @FieldAlign(4)
    public String sequenceNumberEntryNumber;
    @FieldAlign(2) 
    public String recordIdentifier = TSYSConstants.TSYSRecordIdentifiers.BATCH_HEADER;
    @NonNull
    @FieldAlign(value = 16, alignMode = AlignMode.RIGHT)
    public String merchantAccountNumber;
    @FieldAlign(4)
    public String transactionCode;
    @FieldAlign(8)
    public String batchDate;
    @FieldAlign(5)
    public String batchJulianDate;
    @FieldAlign(15)
    public String netDeposit;
    @FieldAlign(4)
    public String rejectReason;
    @FieldAlign(16)
    public String merchantReferenceNumber;
    @FieldAlign(1)
    public String batchHeaderCarryIndicator;
    @FieldAlign(6)
    public String associationNumber;
    @FieldAlign(4)
    public String merchantBankNumber;
    @FieldAlign(1)
    public String debitCreditIndicator;
    @FieldAlign(8)
    public String achPostingDate;
    @FieldAlign(493)
    public String reserved1;
    public static BatchHeader create(int sequenceNumber, String merchantAccountNumber, LocalDate batchDate){
        BatchHeader batchHeader =  new BatchHeader(sequenceNumber, merchantAccountNumber);
        batchHeader.batchDate = batchDate.format(DateTimeFormatter.ofPattern("MMddyyyy"));
        batchHeader.achPostingDate = batchDate.format(DateTimeFormatter.ofPattern("MMddyyyy"));
        return batchHeader;
    }
}
