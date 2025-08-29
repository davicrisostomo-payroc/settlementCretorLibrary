package org.payroc.SettlementCreator.FDC.Models;

import org.payroc.SettlementCreator.Annotations.DateTimeFormat.DateTimeFormat;
import org.payroc.SettlementCreator.Annotations.FieldAlign.AlignMode;
import org.payroc.SettlementCreator.Annotations.FieldAlign.FieldAlign;

import java.time.LocalDate;
import java.time.LocalTime;

public class OmahaAuthSettleHeaderRecord {
    @FieldAlign(2)
    public String recordId ;
    @FieldAlign(value = 10, alignMode = AlignMode.RIGHT)
    public String recordSenderId ;
    @FieldAlign(20)
    public String fileId;
    @DateTimeFormat("yyMMdd")
    public LocalDate fileCreationDate ;
    @DateTimeFormat("HHmmss")
    public LocalTime fileCreationTime ;
    @FieldAlign(1)
    public String cycleId ;
    @FieldAlign(16)
    public String jobName ;
    @FieldAlign(8)
    public String jobId ;

    public static OmahaAuthSettleHeaderRecord Create(LocalDate batchDate)
    {
        OmahaAuthSettleHeaderRecord record = new OmahaAuthSettleHeaderRecord();
        record.cycleId = "C";
        record.fileCreationDate = batchDate;
        record.fileCreationTime = LocalTime.now();
        record.fileId = "PIN DEBIT SETTLEMENT";
        //record.jobId = "JOB12345";
        record.jobName = "CDCR9000JOB12345";
        record.recordId = "FH";
        record.recordSenderId = "FD-OMAHA";
        return record;
    }
}
