package org.payroc.SettlementCreator.TSYS.D256.Models;

import org.payroc.SettlementCreator.Annotations.FieldAlign.AlignMode;
import org.payroc.SettlementCreator.Annotations.FieldAlign.FieldAlign;
import lombok.Data;

@Data
public class GeneralExtensionRecord {

    @FieldAlign(value = 7, padChar = '0')
    public Integer sequenceNumber;
    @FieldAlign(4)
    public String transactionCode;
    @FieldAlign(5) 
    public String formatIndicator;
    @FieldAlign(value = 12, alignMode = AlignMode.RIGHT)
    public String pointOfSaleDataCode;
    @FieldAlign(3) 
    public String programRegistrationIdentifier;
    @FieldAlign(2) 
    public String productTypeIdentification;
    @FieldAlign(2) 
    public String filer1;
    @FieldAlign(2) 
    public String mediaCode;
    @FieldAlign(2) 
    public String submissionMethod;
    @FieldAlign(4) 
    public String cardExpiryDate;
    @FieldAlign(6) 
    public String transactionTime;
    @FieldAlign(3) 
    public String serviceCode;
    @FieldAlign(14) 
    public String customerServiceNumber;
    @FieldAlign(1) 
    public String partialShipmentIndicator;
    @FieldAlign(6) 
    public String localTransactionTime;
    @FieldAlign(11) 
    public String paymentFacilitatorId;
    @FieldAlign(11) 
    public String iSOId;
    @FieldAlign(2) 
    public String businessAppId;
    //@FieldAlign(6) 
    //public String systemTraceAuditNumber;
    //@FieldAlign(3) 
    //public String pOSEntryMode;
    //@FieldAlign(2) 
    //public String trackConditionCode;
    //@FieldAlign(13) 
    //public String pOSDataCode;
    @FieldAlign(6) 
    public String processingCode;
    @FieldAlign(1) 
    public String pOSInteractionTerminalCapabilities;
    @FieldAlign(12) 
    public String pointOfInteractionAmount;
    //@FieldAlign(12) 
    //public String pointOfInteractionAmountConverted;
    @FieldAlign(3) 
    public String pointOfInteractionCurrencyCode;
    @FieldAlign(1) 
    public String addressVerificationServiceResponseCode;
    @FieldAlign(3) 
    public String visaFeeProgramIndicator;
    @FieldAlign(5) 
    public String agentUniqueIdentifier;
    //@FieldAlign(1) 
    //public String captureEndpointCode;
    @FieldAlign(20) 
    public String sellerID;
    //@FieldAlign(12) 
    //public String transactionFeeAmount;
    //@FieldAlign(1) 
    //public String transactionFeeIndicator;
    //@FieldAlign(3) 
    //public String cardHolderBillingCurrencyCode;
    @FieldAlign(7) 
    public String filer2;
    @FieldAlign(2) 
    public String deviceType;
    @FieldAlign(1) 
    public String spendQualifiedIndicator;
    @FieldAlign(1) 
    public String filer3;
    @FieldAlign(1) 
    public String dynamicCurrencyConversionIndicator;
    @FieldAlign(33) 
    public String filer4;
    @FieldAlign(4) 
    public String messageReasonCode;
    @FieldAlign(15) 
    public String subMerchantId;
    @FieldAlign(35) 
    public String filer5;
    @FieldAlign(2) 
    public String transitTransactionTypeIndicator;
    @FieldAlign(2) 
    public String transportationModeIndicator;
    @FieldAlign(5)
    public String extensionRecordIndicator;
    private GeneralExtensionRecord (Builder builder)
    {
        this.sequenceNumber = builder.sequenceNumber;
        this.pointOfSaleDataCode = builder.pointOfSaleDataCode;
        this.cardExpiryDate = builder.cardExpiryDate;
        this.addressVerificationServiceResponseCode = builder.addressVerificationServiceResponseCode;
        this.formatIndicator = builder.formatIndicator;
        this.transactionCode = builder.transactionCode;
    }
    public static class Builder{
        private int sequenceNumber;
        private String pointOfSaleDataCode;
        private String cardExpiryDate;
        private String addressVerificationServiceResponseCode;
        private String formatIndicator;
        private String transactionCode;

        public Builder(int sequenceNumber){
            this.sequenceNumber = sequenceNumber;
        }
        public Builder setPointOfSaleDataCode(String pointOfSaleDataCode) {
            this.pointOfSaleDataCode = pointOfSaleDataCode;
            return this;
        }
        public Builder setCardExpiryDate(String cardExpiryDate){
            this.cardExpiryDate = cardExpiryDate;
            return this;
        }
        public Builder setAddressVerificationServiceResponseCode(String avs){
            this.addressVerificationServiceResponseCode = avs;
            return this;
        }
        public Builder setFormatIndicator(String formatIndicator) {
            this.formatIndicator = formatIndicator;
            return this;
        }
        public Builder setTransactionCode(String transactionCode) {
            this.transactionCode = transactionCode;
            return this;
        }
        public GeneralExtensionRecord build(){
            return new GeneralExtensionRecord (this);
        }
    }
}
