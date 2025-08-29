package org.payroc.SettlementCreator.TSYS.DDF.Models;

import org.payroc.SettlementCreator.Annotations.FieldAlign.AlignMode;
import org.payroc.SettlementCreator.Annotations.FieldAlign.FieldAlign;
import org.payroc.SettlementCreator.Models.TSYSConstants;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class TransmissionTrailer {
    @NonNull
    @FieldAlign(value = 7, padChar = '0')
    public Integer sequenceNumber;
    @FieldAlign(6)
    public String entryRunNumber;
    @FieldAlign(4)
    public String sequenceNumberEntryNumber;
    @FieldAlign(2) public String recordIdentifier = TSYSConstants.TSYSRecordIdentifiers.TRANSMISSION_TRAILER;
    @FieldAlign(value = 16, alignMode = AlignMode.RIGHT)
    public String merchantAccountNumber;
    @FieldAlign(4)
    public String transactionCode;
    @FieldAlign(12)
    public String numberDepositSales;
    @FieldAlign(15)
    public String dollarAmountDepositSales;
    @FieldAlign(12)
    public String numberDepositCredit;
    @FieldAlign(15)
    public String dollarAmountDepositCredit;
    @FieldAlign(12)
    public String numberCashAdvance;
    @FieldAlign(15)
    public String dollarAmountCashAdvance;
    @FieldAlign(12)
    public String numberNetDeposit;
    @FieldAlign(15)
    public String dollarAmountNetDeposit;
    @FieldAlign(1)
    public String dollarAmountNetDepositSymbol;
    @FieldAlign(12)
    public String numberMerchantAdjustment;
    @FieldAlign(15)
    public String dollarAmountMerchantAdjustment;
    @FieldAlign(1)
    public String dollarAmountMerchantAdjustmentSymbol;
    @FieldAlign(12)
    public String numberDraftA;
    @FieldAlign(15)
    public String dollarAmountDraftA;
    @FieldAlign(1)
    public String dollarAmountDraftASymbol;
    @FieldAlign(12)
    public String numberNonFinancialDebit;
    @FieldAlign(15)
    public String dollarAmountNonFinancialDebit;
    @FieldAlign(12)
    public String numberNonFinancialCredit;
    @FieldAlign(15)
    public String dollarAmountNonFinancialCredit;
    @FieldAlign(342)
    public String reserved1;
    public static TransmissionTrailer create(int sequenceNumber){
        return new TransmissionTrailer(sequenceNumber);
    }
}
