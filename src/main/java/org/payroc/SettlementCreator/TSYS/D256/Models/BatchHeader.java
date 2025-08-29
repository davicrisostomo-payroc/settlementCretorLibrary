package org.payroc.SettlementCreator.TSYS.D256.Models;

import org.payroc.SettlementCreator.Annotations.FieldAlign.FieldAlign;
import org.payroc.SettlementCreator.Models.TSYSConstants;
import lombok.Data;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class BatchHeader {
    @Getter
    @NonNull
    @FieldAlign(value = 7, padChar = '0')
    private Integer sequenceNumber;
    @FieldAlign(4)
    public final String transactionCode = TSYSConstants.TSYSTransactionCodes.BATCH_HEADER;
    @FieldAlign(4)
    public String transmitBankNumber;
    @FieldAlign(5)
    public String batchFormatIdentifier;
    @FieldAlign(3)
    public String julianDayOfYear;
    @FieldAlign(4)
    public String batchNumber;
    @FieldAlign(3)
    public String batchOperatorInitials;
    @FieldAlign(3)
    public String batchItemRetentionLocation;
    @FieldAlign(11)
    public String beginningTransactionReferenceNumber;
    @FieldAlign(6)
    public String transactionDateOverride;
    @FieldAlign(1)
    public String expandedTrailerAmountsIndicator;
    @FieldAlign(205)
    public String reserved;
    public static BatchHeader create(int sequenceNumber){
        return new BatchHeader(sequenceNumber);
    }
}