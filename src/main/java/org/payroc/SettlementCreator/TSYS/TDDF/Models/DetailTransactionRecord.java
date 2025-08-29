package org.payroc.SettlementCreator.TSYS.TDDF.Models;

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
    @FieldAlign(4)
    public String bankNumber;
    @FieldAlign(value = 16, alignMode = AlignMode.RIGHT)
    public String merchantAccountNumber;
    @FieldAlign(6)
    public String associationNumber1;
    @FieldAlign(6)
    public String groupNumber;
    @FieldAlign(4)
    public String transactionCode;
    @FieldAlign(6)
    public String associationNumber2;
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
    public String cardholderAccountNumber;/**/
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
    public String aci;/**/
    @FieldAlign(value = 15, padChar = '0')
    public String transactionIdentifier;
    @FieldAlign(1)
    public String draftAFlag = "Y";
    @FieldAlign(3)
    public String authCurrencyCode;
    @FieldAlign(12)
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
    @FieldAlign(value = 1, alignMode = AlignMode.RIGHT)
    public String debitCreditIndicator = "D";
    @FieldAlign(1)
    public String reversalFlag;
    @FieldAlign(25)
    public String merchantName;
    @FieldAlign(value = 6, alignMode = AlignMode.RIGHT)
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
    public String transactionTypeIdentifier;
    @FieldAlign(3)
    public String cardType2;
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
    @FieldAlign(1)
    public String foreignExchangeFlag;
    @FieldAlign(3)
    public String visaFeeProgramIndicator;
    @FieldAlign(2)
    public String transactionFeeCreditIndicator;
    @FieldAlign(17)
    public String transactionFeeAmount;
    @FieldAlign(11)
    public String transactionFeeAmountInCardholderBillingCurrency;
    @FieldAlign(2)
    public String iasfFeeType;
    @FieldAlign(11)
    public String iasfFeeAmount;
    @FieldAlign(1)
    public String iasDebitOrCreditIndicator;
    @FieldAlign(12)
    public String merchantAssignedReferenceNumber;
    @FieldAlign(15)
    public String netDepositAdjustmentAmount;
    @FieldAlign(1)
    public String netDepositAdjustmentDC;
    @FieldAlign(15)
    public String mCCashBackFee;
    @FieldAlign(1)
    public String mCCashBackFeeSign;
    @FieldAlign(10)
    public String amexIndustrySENumber;
    @FieldAlign(20)
    public String amexMerchantSellerID;
    @FieldAlign(25)
    public String amexMerchantSellerName;
    @FieldAlign(25)
    public String amexMerchantSellerAddress;
    @FieldAlign(16)
    public String amexMerchantSellerPhone;
    @FieldAlign(10)
    public String amexMerchantSellerPostalCode;
    @FieldAlign(40)
    public String amexMerchantSellerEmail;
    @FieldAlign(2)
    public String mastercardTransactionIntegrityClass;
    @FieldAlign(3)
    public String equipmentSourceIdentification;
    @FieldAlign(3)
    public String operatorID;
    @FieldAlign(1)
    public String requestedPaymentService;
    @FieldAlign(12)
    public String totalAuthorizedAmount;
    @FieldAlign(value = 17, alignMode = AlignMode.RIGHT)
    public String interchangeFeeAmount = "0000000000000.22";
    @FieldAlign(3)
    public String mastercardWalletIdentifier;
    @FieldAlign(1)
    public String visaSpecialConditionIndicator;
    @FieldAlign(6)
    public String interchangeBasisPoint;
    @FieldAlign(6)
    public String interchangePerItemRate;
    @FieldAlign(18)
    public String reserved ;

    @Override
    public TSYSBaseRecord initialize(TSYSTransactionData transaction, int sequenceNumber) {
        this.sequenceNumber = sequenceNumber;
        this.cardholderAccountNumber = transaction.accountNumber;
        this.merchantAccountNumber = transaction.merchantId;
        this.transactionAmount = transaction.transactionAmount;
        this.transactionCode = getTransactionCode(transaction.getIsReversal(), transaction.cardType);
        this.authAmount = transaction.authorizationAmount;
        this.transactionIdentifier = transaction.transactionIdentifier;
        this.authorizationNumber = transaction.authorizationCode;
        this.referenceNumber = String.format("%11s", transaction.acquirersInternalRefNumber).replace(" ", "0");
        this.transactionDate = transaction.transactionDate;
        this.submittedInterchange = transaction.interchange;
        this.interchangePerItemRate = transaction.interchangePerItemFee;
        this.interchangeBasisPoint = transaction.interchangeBasisPoint;
        this.cardType = getNetworkIdentifier(transaction.cardType);
        return this;
    }
}
