package org.payroc.SettlementCreator.FDC.Models;

import org.payroc.SettlementCreator.Annotations.DateTimeFormat.DateTimeFormat;
import org.payroc.SettlementCreator.Annotations.FieldAlign.AlignMode;
import org.payroc.SettlementCreator.Annotations.FieldAlign.FieldAlign;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
@Data
public class AuthSettleHeaderRecord {
    @FieldAlign(2)
    public String recordId ;
    @FieldAlign(value = 10, alignMode = AlignMode.RIGHT)
    public String recordSenderId ;
    @FieldAlign(value = 20, alignMode = AlignMode.RIGHT)
    public String fileId ;
    @DateTimeFormat("ddmmyy")
    public LocalDateTime fileCreationDate ;
    @DateTimeFormat("ddmmyy")
    public LocalDateTime fileCreationTime ;
    @FieldAlign(1)
    public String cycleId ;
    @FieldAlign(8)
    public String jobName ;
    @FieldAlign(8)
    public String jobId ;

    public static AuthSettleHeaderRecord Create(String recordSenderId, LocalDate batchDate) {
        AuthSettleHeaderRecord record = new AuthSettleHeaderRecord();
        record.cycleId = "C";
        record.fileCreationDate = batchDate.atTime(LocalTime.now());
        record.fileCreationTime = batchDate.atTime(LocalTime.now());
        record.fileId = "AUTHORIZATIONS";
        record.recordId = "FH";
        record.recordSenderId = recordSenderId;
        return record;
    }
}
