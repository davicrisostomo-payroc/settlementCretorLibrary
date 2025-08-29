package org.payroc.SettlementCreator.TSYS.D256.Models;

import org.payroc.SettlementCreator.Annotations.FieldAlign.FieldAlign;
import org.payroc.SettlementCreator.Models.TSYSConstants;
import lombok.Data;

@Data
public class TransmissionTrailer {

    @FieldAlign(value = 7, padChar = '0')
    public Integer SequenceNumber;
    @FieldAlign(4)
    public String TransactionCode = TSYSConstants.TSYSTransactionCodes.TRANSMISSION_TRAILER;
    @FieldAlign(4)
    public String TransmitBankNumber;
    @FieldAlign(4)
    public String UserAssignedTransmissionNumber;
    @FieldAlign(value = 12, padChar = '0')
    public long AmountOfDebits;
    @FieldAlign(value = 12, padChar = '0')
    public long AmountOfCredits;
    @FieldAlign(12)
    public String AmountOfPayments;
    @FieldAlign(40)
    public String Reserved1;
    @FieldAlign(15)
    public String ExpandedAmountOfDebits;
    @FieldAlign(15)
    public String ExpandedAmountOfCredits;
    @FieldAlign(3)
    public String Reserved2;
    @FieldAlign(15)
    public String ExpandedAmountOfPayments;
    @FieldAlign(113)
    public String Reserved3;
}
