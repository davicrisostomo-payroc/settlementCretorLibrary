package org.payroc.SettlementCreator.FDC.Models;

import org.payroc.SettlementCreator.Annotations.FieldAlign.AlignMode;
import org.payroc.SettlementCreator.Annotations.FieldAlign.FieldAlign;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class AuthSettleTrailerRecord {
    @FieldAlign(2)
    public String recordId ;
    @FieldAlign(6)
    public String fileCreationDate ;
    @FieldAlign(6)
    public String fileCreationTime ;
    @FieldAlign(value = 12, alignMode = AlignMode.RIGHT)
    public String totalRecordCount ;

    public static AuthSettleTrailerRecord Create(int totalRecord, LocalDate batchDate)
    {
        AuthSettleTrailerRecord record = new AuthSettleTrailerRecord();
        record.fileCreationDate = batchDate.format(DateTimeFormatter.ofPattern("ddmmyy"));
        record.fileCreationTime = LocalTime.now().format(DateTimeFormatter.ofPattern("HHmmss"));
        record.recordId = "FT";
        record.totalRecordCount = " " + String.valueOf(totalRecord);
        return record;
    }
}
