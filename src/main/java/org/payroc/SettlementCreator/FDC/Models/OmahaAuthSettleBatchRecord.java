package org.payroc.SettlementCreator.FDC.Models;

import org.payroc.SettlementCreator.Annotations.FieldAlign.AlignMode;
import org.payroc.SettlementCreator.Annotations.FieldAlign.FieldAlign;
import org.payroc.SettlementCreator.Models.FDCTransactionData;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class OmahaAuthSettleBatchRecord {
    @FieldAlign(2)
    public String recordId ;
    @FieldAlign(value = 16, alignMode = AlignMode.RIGHT)
    public String merchantId ;
    //@DateTimeFormat("yyMMdd")
    public String closeDate ;
    //@DateTimeFormat("hhmmss")
    public String closeTime ;
    @FieldAlign(4)
    public String terminalId ;
    @FieldAlign(1)
    public String batchNum ;
    @FieldAlign(value = 3, alignMode = AlignMode.RIGHT)
    public String sequenceNum ;
    @FieldAlign(1)
    public String revisionNum ;
    @FieldAlign(value = 19, padChar = '0')
    public String amount ;
    @FieldAlign(value = 6, alignMode = AlignMode.RIGHT)
    public String itemCount ;
    @FieldAlign(1)
    public String statusCode ;
    @FieldAlign(1)
    public String captureCode ;
    @FieldAlign(1)
    public String closeTypeCode ;
    @FieldAlign(1)
    public String suspenseIndicator ;
    @FieldAlign(value = 19, padChar = '0')
    public String hostAmount ;

    public static OmahaAuthSettleBatchRecord Create(FDCTransactionData transaction, LocalDate batchDate) {
        OmahaAuthSettleBatchRecord record = new OmahaAuthSettleBatchRecord();
        record.recordId = "BH";
        record.closeDate = batchDate.format(DateTimeFormatter.ofPattern("yyMMdd"));
        record.closeTime = LocalTime.now().format(DateTimeFormatter.ofPattern("HHmmss"));
        record.terminalId = "0001";
        record.batchNum = "0";
        record.captureCode = "H";
        record.closeTypeCode = "0";
        record.itemCount = "000";
        record.revisionNum = "";
        record.sequenceNum = " ";
        record.statusCode = "0";
        record.suspenseIndicator = "0";
        return record;
    }
}
