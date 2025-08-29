package org.payroc.SettlementCreator.FDC.Models;

import org.payroc.SettlementCreator.Annotations.FieldAlign.AlignMode;
import org.payroc.SettlementCreator.Annotations.FieldAlign.FieldAlign;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class OmahaAuthSettleTrailerRecord {
    @FieldAlign(2)
    public String recordId ;
    @FieldAlign(6)
    public String fileCreationDate ;
    @FieldAlign(6)
    public String fileCreationTime ;
    @FieldAlign(value = 12, alignMode = AlignMode.RIGHT)
    public String totalRecordCount ;

    public static OmahaAuthSettleTrailerRecord Create(int totalRecord, LocalDate batchDate)
    {
        OmahaAuthSettleTrailerRecord record = new OmahaAuthSettleTrailerRecord();
        record.fileCreationDate = batchDate.format(DateTimeFormatter.ofPattern("yyddMM"));
        record.fileCreationTime = LocalTime.now().format(DateTimeFormatter.ofPattern("HHmmss"));
        record.recordId = "FT";
        record.totalRecordCount = " " + String.valueOf(totalRecord);
        return record;
    }
}
