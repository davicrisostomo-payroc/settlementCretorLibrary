package org.payroc.SettlementCreator.Models;

import lombok.Data;

@Data
public class TSYSGeneralData {
    public String pointOfSaleDataCode;
    public String programRegistrationIdentifier;
    public String productTypeIdentification;
    public String mediaCode;
    public String submissionMethod;
    public Integer cardExpiryDate;
    public Integer transactionTime;
    public Integer serviceCode;
    public String customerServiceNumber;
    public String partialShipmentIndicator;
    public String localTransactionTime;
    public String paymentFacilitatorId;
    public String iSOId;
    public String businessAppId;
    public Integer systemTraceAuditNumber;
    public Integer pOSEntryMode;
    public String trackConditionCode;
    public String pOSDataCode;
    public String processingCode;
    public String pOSInteractionTerminalCapabilities;
    public String pointOfInteractionAmount;
    public String pointOfInteractionAmountConverted;
    public Integer pointOfInteractionCurrencyCode;
    public String addressVerificationServiceResponseCode;
    public String visaFeeProgramIndicator;
    public String agentUniqueIdentifier;
    public String captureEndpointCode;
    public String sellerID;
    public String transactionFeeAmount;
    public String transactionFeeIndicator;
    public String cardHolderBillingCurrencyCode;
    public String deviceType;
    public String spendQualifiedIndicator;
    public String dynamicCurrencyConversionIndicator;
    public String messageReasonCode;
    public String subMerchantId;
    public String transitTransactionTypeIndicator;
    public String transportationModeIndicator ;
    public String extensionRecordIndicator;
}
