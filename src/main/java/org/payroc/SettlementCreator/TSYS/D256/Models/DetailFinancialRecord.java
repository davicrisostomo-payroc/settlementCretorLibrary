package org.payroc.SettlementCreator.TSYS.D256.Models;

import org.payroc.SettlementCreator.Annotations.DateTimeFormat.DateTimeFormat;
import org.payroc.SettlementCreator.Annotations.FieldAlign.FieldAlign;
import org.payroc.SettlementCreator.Models.CardType;
import org.payroc.SettlementCreator.Models.TSYSBaseRecord;
import org.payroc.SettlementCreator.Models.TSYSTransactionData;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.util.Arrays;

@Data
@EqualsAndHashCode(callSuper = true)
public class DetailFinancialRecord extends TSYSBaseRecord {
    @FieldAlign(value = 7, padChar = '0')
    public Integer sequenceNumber;
    @FieldAlign(4)
    public String transactionCode;
    @FieldAlign(16) 
    public String accountNumber;
    @FieldAlign(3) 
    public String accountNumberExpansion;
    @DateTimeFormat("MMddyy")
    public LocalDateTime transactionDate;
    @FieldAlign(1) 
    public String authorizationData;
    @FieldAlign(1) 
    public char cardType;
    @FieldAlign(1) 
    public String prepaidCardIndicator;
    @FieldAlign(value = 12, padChar = '0')
    public Integer transactionAmount;
    @FieldAlign(25) 
    public String merchantDbaName;
    @FieldAlign(13) 
    public String merchantCity;
    @FieldAlign(3) 
    public String provinceCode;
    @FieldAlign(1) 
    public String extendedFreeTextFlag;
    @FieldAlign(3) 
    public String merchantCountryCode;
    @FieldAlign(4) 
    public String merchantCategoryCode;
    @FieldAlign(5) 
    public String merchantPostCode;
    @FieldAlign(6) 
    public String authorizationCode;
    @FieldAlign(11) 
    public String acquirersInternalRefNumber;
    @FieldAlign(1) 
    public String authorizationSourceCode;
    @FieldAlign(1) 
    public String cardholderIdentificationMethod;
    @FieldAlign(1) 
    public String acceptanceTerminalIndicator;
    @FieldAlign(1) 
    public String reimbursementAttributeCode;
    @FieldAlign(1) 
    public String chipConditionCode;
    @FieldAlign(1) 
    public String commerceIndicator;
    @FieldAlign(2) 
    public String posEntryMode;
    @FieldAlign(1) 
    public String VisaAuthorizationCharacteristicsIndicator;
    @FieldAlign(value = 15, padChar = '0')
    public String transactionIdentifier;
    @FieldAlign(3) 
    public String authorizationCurrencyCode;
    @FieldAlign(value = 12, padChar = '0')
    public Integer authorizationAmount;
    @FieldAlign(3) 
    public String ValidationCode;
    @FieldAlign(1) 
    public String reserved4;
    @FieldAlign(2) 
    public String responseCode;
    @FieldAlign(6) 
    public String authorizationDate;
    @FieldAlign(1) 
    public String reserved7;
    @FieldAlign(1) 
    public String transactionTender;
    @FieldAlign(3) 
    public String debitNetworkIdentifier;
    @FieldAlign(1) 
    public String switchSettledIdentifier;
    @FieldAlign(5) 
    public String extensionRecordIndicator;
    @FieldAlign(1) 
    public String requestedPaymentServiceIndicator;
    @FieldAlign(6)
    //Can contain different information based on card type. See Draft256 file spec page 69.
    public String salesTaxInformation;
    @FieldAlign(2) 
    public String transactionCategoryIndicator;
    @FieldAlign(15) 
    public String cardAcceptorIdentifier;
    @FieldAlign(8) 
    public String interactionTerminalIdentifier;
    @FieldAlign(1) 
    public String discoverAmexFlag;
    @FieldAlign(1) 
    public String electronicTransactionIndicator;
    @FieldAlign(9) 
    public String cashBackAmount;
    @FieldAlign(1)
    public String storeType;
    @FieldAlign(8) 
    public String invoiceNumber;
    @FieldAlign(1) 
    public String refundRiskTypeIndicator;
    @FieldAlign(3) 
    public String mastercardWalletIdentifier;
    @FieldAlign(2) 
    public String transactionIntegrityClass;
    @FieldAlign(3) 
    public String reserved9;
    @FieldAlign(3) 
    public String insuranceCode;
    @FieldAlign(1) 
    public String visaServiceDevelopmentIndicator;
    @FieldAlign(5) 
    public String registerNumber;
    @FieldAlign(1) 
    public String originalEsidCode;
    @FieldAlign(1) 
    public String posEnvironment;
    public DetailFinancialRecord() { }
    public DetailFinancialRecord initialize(TSYSTransactionData transaction, int sequenceNumber) {
        this.sequenceNumber = sequenceNumber;
        this.transactionAmount = transaction.transactionAmount;
        this.accountNumber = this.getAccountNumber(transaction.accountNumber); //card number
        this.accountNumberExpansion = this.getAccountNumberExpansion(transaction.accountNumber);
        this.transactionDate = transaction.transactionDate;
        this.cardType = getCardTypeOutput(transaction.cardType);
        this.acquirersInternalRefNumber = transaction.acquirersInternalRefNumber;
        this.authorizationAmount = transaction.authorizationAmount;
        this.authorizationCode = transaction.authorizationCode;
        this.transactionIdentifier = transaction.transactionIdentifier;
        this.transactionCode = getTransactionCode(transaction.isReversal, transaction.cardType);
        this.debitNetworkIdentifier = getNetworkIdentifier(transaction.cardType);
        //this.transactionDate.setPattern("MMddyy");
        return this;
    }
    public static char getCardTypeOutput(CardType cardType) {
        CardType[] otherCardTypes = {
                CardType.EBT,
                CardType.PINDEBIT
        };
        return Arrays.asList(otherCardTypes).contains(cardType) ?
                CardType.OTHER.toString().charAt(0) :
                cardType.toString().charAt(0);
    }
    private String getAccountNumber(String accountNumber){
        return accountNumber.length() > 16 ? accountNumber.substring(0,16) : accountNumber;
    }
    private String getAccountNumberExpansion(String accountNumber){
        return accountNumber.length() > 16 ? accountNumber.substring(16) : "";
    }
}
