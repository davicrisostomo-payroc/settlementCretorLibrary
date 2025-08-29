package org.payroc.SettlementCreator.TSYS.DDF.Models;

import org.payroc.SettlementCreator.Annotations.FieldAlign.AlignMode;
import org.payroc.SettlementCreator.Annotations.FieldAlign.FieldAlign;

public class PurchasingCardOneExtensionRecord {
    @FieldAlign(7)
    public String sequenceNumber;
    @FieldAlign(6)
    public String entryRunNumber;
    @FieldAlign(4)
    public String sequenceNumberEntryRun;
    @FieldAlign(2)
    public String recordIdentifier;
    @FieldAlign(value = 16, alignMode = AlignMode.RIGHT)
    public String merchantAccountNumber;
    @FieldAlign(4)
    public String transactionCode;
    @FieldAlign(12)
    public String vatTaxAmountFreight;
    @FieldAlign(4)
    public String vatTaxRateFreight;
    @FieldAlign(4)
    public String reserved1;
    @FieldAlign(17)
    public String productIdentifierVs;
    @FieldAlign(8)
    public String productIdentifierAm;
    @FieldAlign(25)
    public String customerCode;
    @FieldAlign(1)
    public String localTax;
    @FieldAlign(12)
    public String localTaxAmount;
    @FieldAlign(12)
    public String freightAmount;
    @FieldAlign(10)
    public String destinationZip;
    @FieldAlign(4)
    public String merchantType;
    @FieldAlign(12)
    public String dutyAmount;
    @FieldAlign(10)
    public String merchantTaxId;
    @FieldAlign(10)
    public String shipFromZopCode;
    @FieldAlign(1)
    public String nationalTaxIncluded;
    @FieldAlign(12)
    public String nationalAltTaxAmount;
    @FieldAlign(12)
    public String otherTax;
    @FieldAlign(3)
    public String destinationCountryCode;
    @FieldAlign(17)
    public String merchantReferenceNumber;
    @FieldAlign(12)
    public String discountAmount;
    @FieldAlign(20)
    public String merchantVatRegistration;
    @FieldAlign(13)
    public String customerVatRegistration;
    @FieldAlign(4)
    public String summaryCommodityCode;
    @FieldAlign(15)
    public String vatInvoiceReferenceNumber;
    @FieldAlign(6)
    public String orderDate;
    @FieldAlign(1)
    public String detailRecordToFollow;
    @FieldAlign(329)
    public String reserved2;
}
