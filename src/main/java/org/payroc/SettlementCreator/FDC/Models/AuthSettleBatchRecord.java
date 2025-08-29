package org.payroc.SettlementCreator.FDC.Models;

import org.payroc.SettlementCreator.Annotations.FieldAlign.FieldAlign;
import lombok.Data;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class AuthSettleBatchRecord {
    @NonNull
    @FieldAlign(2)
    public String recordId;
    @FieldAlign(16)
    public String merchantId;
    @FieldAlign(8)
    public String closeDate;
    @FieldAlign(6)
    public String closeTime;
    @FieldAlign(8)
    public String terminalId;
    @FieldAlign(11)
    public String batchNum;
    @FieldAlign(3)
    public String sequenceNum;
    @FieldAlign(1)
    public String revisionNum;
    @FieldAlign(19)
    public String amount;
    @FieldAlign(12)
    public String itemCount;
    @FieldAlign(1)
    public String statusCode;
    @FieldAlign(1)
    public String captureCode;
    @FieldAlign(1)
    public String closeTypeCode;
    @FieldAlign(1)
    public String suspenseIndicator;
    @FieldAlign(19)
    public String hostAmount;

    public static AuthSettleBatchRecord Create(){
        return new AuthSettleBatchRecord("BH");
    }
}
