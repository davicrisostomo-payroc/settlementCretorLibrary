package org.payroc.SettlementCreator.TSYS.DDF.Models;

import org.payroc.SettlementCreator.Annotations.FieldAlign.FieldAlign;
import org.payroc.SettlementCreator.Models.TSYSConstants;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
@RequiredArgsConstructor
public class TransmissionHeader {
    @NonNull
    @FieldAlign(value = 7, padChar = '0')
    public Integer sequenceNumber;
    @FieldAlign(10)
    public String filler1;
    @FieldAlign(2)
    public String recordIdentifier = TSYSConstants.TSYSRecordIdentifiers.TRANSMISSION_HEADER;
    @FieldAlign(20)
    public String filler2;
    @NonNull
    @FieldAlign(6)
    public String postingDate;
    @NonNull
    @FieldAlign(6)
    public String systemDate;
    @FieldAlign(4)
    public String transmitBank;
    @FieldAlign(545)
    public String reserved1;

    public static class Builder{
        private String postingDate;
        private String systemDate;

       public TransmissionHeader build(int sequenceNumber, LocalDate batchDate){
            this.postingDate = batchDate.format(DateTimeFormatter.ofPattern("MMddyy"));
            this.systemDate = batchDate.format(DateTimeFormatter.ofPattern("MMddyy"));
            return new TransmissionHeader(sequenceNumber, this.postingDate, this.systemDate);
       }
    }
}
