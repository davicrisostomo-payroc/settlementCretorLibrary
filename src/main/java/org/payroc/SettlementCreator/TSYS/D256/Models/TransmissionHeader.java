package org.payroc.SettlementCreator.TSYS.D256.Models;

import org.payroc.SettlementCreator.Annotations.FieldAlign.FieldAlign;
import org.payroc.SettlementCreator.Models.TSYSConstants;
import lombok.Data;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class TransmissionHeader {
    @NonNull
    @FieldAlign(value = 7, padChar = '0')
    public Integer sequenceNumber;// { get; private set; }
    @FieldAlign(4)
    public String transactionCode = TSYSConstants.TSYSTransactionCodes.TRANSMISSION_HEADER;
    @FieldAlign(4)
    public String transmitBankNumber;
    @FieldAlign(4)
    public String userAssignedTransmissionNumber;
    @FieldAlign(8)
    public String transmissionNameIdentification;
    @FieldAlign(12)
    public String userSecurityPassword;
    @FieldAlign(3)
    public String transmissionDateJulian;
    @FieldAlign(6)
    public String transmissionDateGregorian;
    @FieldAlign(6)
    public String transmissionDescriptionCode;
    @FieldAlign(1)
    public String preprocessFlag;
    @FieldAlign(4)
    public String vendorIdentifierExpansion;
    @FieldAlign(1)
    public String commingledFileProcessingFlag;
    @FieldAlign(3)
    public String multiCurrencyCurrencyCode;
    @FieldAlign(33)
    public String reserved1;
    @FieldAlign(1)
    public String eccbQualificationFlag;
    @FieldAlign(3)
    public String vendorIdentifier;
    @FieldAlign(8)
    public String mailboxTransmissionIdentifier;
    @FieldAlign(7)
    public String mailboxBatchNumber;
    @FieldAlign(5)
    public String mailboxTransmissionDate;
    @FieldAlign(4)
    public String mailboxTransmissionTime;
    @FieldAlign(3)
    public String reserved2;
    @NonNull
    @FieldAlign(1)
    public String twoFiveSixByteTransmissionIdentifierFlag; //{ get; private set; }
    @FieldAlign(1)
    public String expandedTrailerAmountsIndicator;
    @FieldAlign(127)
    public String reserved3;
    
    public static TransmissionHeader Create(int sequenceNumber) {
        return new TransmissionHeader (sequenceNumber,"Y");
    }
}
