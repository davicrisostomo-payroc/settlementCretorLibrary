package org.payroc.SettlementCreator.TSYS.DDF.Models;

import org.payroc.SettlementCreator.Annotations.DateTimeFormat.DateTimeFormat;
import org.payroc.SettlementCreator.Annotations.FieldAlign.AlignMode;
import org.payroc.SettlementCreator.Annotations.FieldAlign.FieldAlign;
import org.payroc.SettlementCreator.Models.TSYSBaseRecord;
import org.payroc.SettlementCreator.Models.TSYSConstants;
import org.payroc.SettlementCreator.Models.TSYSTransactionData;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
public class DetailTransactionRecord extends TSYSBaseRecord {

    @FieldAlign(value = 7, padChar = '0')
    public Integer sequenceNumber;
    @FieldAlign(6) 
    public String entryRunNumber;
    @FieldAlign(4) 
    public String sequenceNumberEntryRun;
    @FieldAlign(2) 
    public String recordIdentifier = TSYSConstants.TSYSRecordIdentifiers.DETAIL_RECORD;
    @FieldAlign(value = 16, alignMode = AlignMode.RIGHT)
    public String merchantAccountNumber;
    @FieldAlign(4)
    public String transactionCode;
    @FieldAlign(6) 
    public String associationNumber;
    @FieldAlign(value = 23, alignMode = AlignMode.RIGHT)
    public String referenceNumber;
    @DateTimeFormat("MMddyyyy")
    public LocalDateTime transactionDate;
    @FieldAlign(value = 11, padChar = '0')
    public Integer transactionAmount;
    @FieldAlign(5)
    public String batchJulianDate;
    @FieldAlign(15)
    public String netDeposit;
    @FieldAlign(value = 19, alignMode = AlignMode.RIGHT)
    public String cardholderAccountNumber;
    @FieldAlign(2)
    public String bestInterchangeEligible;
    @FieldAlign(2)
    public String trackDataConditionCode;
    @FieldAlign(4)
    public String downgradeReason1;
    @FieldAlign(4)
    public String downgradeReason2;
    @FieldAlign(10)
    public String downgradeReason3;
    @FieldAlign(1)
    public String onlineEntry;
    @FieldAlign(1)
    public String achFlag;
    @FieldAlign(1)
    public String authSource;
    @FieldAlign(1)
    public String cardholderIdMethod;
    @FieldAlign(1)
    public String catIndicator;
    @FieldAlign(1)
    public String reimbursementAttribute;
    @FieldAlign(1)
    public String mailTelephoneOrderIndicator;
    @FieldAlign(1)
    public String aci;
    @FieldAlign(value = 15, padChar = '0')
    public String transactionIdentifier;
    @FieldAlign(1)
    public String draftAFlag;
    @FieldAlign(3) 
    public String authCurrencyCode;
    @FieldAlign(value = 12, padChar = '0')
    public Integer authAmount;
    @FieldAlign(4)
    public String validationCode;
    @FieldAlign(2)
    public String authResponseCode;
    @FieldAlign(3)
    public String networkIdentifierDebit;
    @FieldAlign(1)
    public String switchSettledIndicator;
    @FieldAlign(2)
    public String posEntryMode;
    @FieldAlign(1)
    public String debitCreditIndicator;
    @FieldAlign(1)
    public String reversalFlag;
    @FieldAlign(25)
    public String merchantName;
    @FieldAlign(6)
    public String authorizationNumber;
    @FieldAlign(4)
    public String rejectReason;
    @FieldAlign(2)
    public String cardType;
    @FieldAlign(3)
    public String currencyCode;
    @FieldAlign(11)
    public String originalTransactionAmount;
    @FieldAlign(1)
    public String foreignCardIndicator;
    @FieldAlign(1)
    public String carryoverIndicator;
    @FieldAlign(2)
    public String extensionRecordIndicator;
    @FieldAlign(4)
    public String mccCode;
    @FieldAlign(8)
    public String terminalId;
    @FieldAlign(3)
    public String discoverPosEntryMode;
    @FieldAlign(25)
    public String purchaseId;
    @FieldAlign(9)
    public String cashBackAmount;
    @FieldAlign(1)
    public String cashBackAmountSymbol;
    @FieldAlign(13)
    public String posDataCode;
    @FieldAlign(3)
    public String programRegistrationId;
    @FieldAlign(3)
    public String cardTypeExtended;
    @FieldAlign(2)
    public String productId;
    @FieldAlign(5)
    public String submittedInterchange;
    @FieldAlign(6)
    public String systemTraceAuditNumber;
    @FieldAlign(2)
    public String discoverTransactionType;
    @FieldAlign(6)
    public String localTransactionTime;
    @FieldAlign(6)
    public String discoverProcessingCode;
    @FieldAlign(1)
    public String commercialCardServiceIndicator;
    @FieldAlign(9)
    public String cardFeeAmount;
    @FieldAlign(1)
    public String foreignCurrencyFee;
    @FieldAlign(1)
    public String dccIndicator;
    @FieldAlign(1)
    public String regulatedIndicator;
    @FieldAlign(9)
    public String visaIntegrityFee;
    @FieldAlign(2)
    public String iasfFeeType;
    @FieldAlign(11)
    public String iasfFeeAmount;
    @FieldAlign(1)
    public String debitOrCreditIndicator;
    @FieldAlign(15)
    public String adjustmentAmount;
    @FieldAlign(1)
    public String debitCreditIndicatorExtended;
    @FieldAlign(15)
    public String cashbackFeeAmount;
    @FieldAlign(1)
    public String cashbackFeeSymbol;
    @FieldAlign(10)
    public String industrySe;
    @FieldAlign(20)
    public String sellerId;
    @FieldAlign(25)
    public String sellerDba;
    @FieldAlign(25)
    public String sellerAddress;
    @FieldAlign(16)
    public String sellerPhone;
    @FieldAlign(10)
    public String sellerPostalCode;
    @FieldAlign(40)
    public String sellerEmail;
    @FieldAlign(8)
    public String mcLaneId;
    @FieldAlign(26)
    public String reserved1;

    @Override
    public DetailTransactionRecord initialize(TSYSTransactionData transactionData, int sequenceNumber) {
        this.sequenceNumber = sequenceNumber;
        this.cardholderAccountNumber = transactionData.accountNumber;
        this.merchantAccountNumber = transactionData.merchantId;
        this.transactionAmount = transactionData.transactionAmount;
        this.transactionCode = getTransactionCode(transactionData.isReversal, transactionData.cardType);
        this.authAmount = transactionData.authorizationAmount;
        this.transactionIdentifier = transactionData.transactionIdentifier;
        this.authorizationNumber = transactionData.authorizationCode;
        this.referenceNumber = String.format("%11s", transactionData.acquirersInternalRefNumber).replace(" ", "0");
        this.transactionDate = transactionData.transactionDate;
        this.submittedInterchange = transactionData.interchange;
        this.cardType = getNetworkIdentifier(transactionData.cardType);
        //this.transactionDate.setPattern("MMddyyyy");
        return this;
    }
}
