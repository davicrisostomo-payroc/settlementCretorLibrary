package org.payroc.SettlementCreator.TSYS.D256.Models;

import org.payroc.SettlementCreator.Annotations.FieldAlign.AlignMode;
import org.payroc.SettlementCreator.Annotations.FieldAlign.FieldAlign;
import org.payroc.SettlementCreator.Models.TSYSConstants;
import lombok.Data;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class MerchantHeader {
        @NonNull
        @FieldAlign(value = 7, padChar = '0')
        public Integer  sequenceNumber;
        @FieldAlign(4)
        public String transactionCode = TSYSConstants.TSYSTransactionCodes.MERCHANT_HEADER;
        @FieldAlign(value = 16, alignMode = AlignMode.RIGHT)
        public String merchantAccountNumber;
        @FieldAlign(11)
        public String beginningTransactionReferenceNumber;
        @FieldAlign(value = 11, padChar = '0')
        public String netDepositAmounts;
        @FieldAlign(9)
        public String totalAmountOfDiscount;
        @FieldAlign(3)
        public String batchItemRetentionLocation;
        @FieldAlign(1)
        public String largeTicketIndicator;
        @FieldAlign(2)
        public String pointOfSaleInteractionTerminalCapabilities;
        @FieldAlign(4)
        public String merchantCategoryCode;
        @FieldAlign(3)
        public String sourceCurrencyCode;
        @FieldAlign(15)
        public String CardAcceptorIdentifier;
        @FieldAlign(1)
        public String adjustedTransactionIndicator;
        @FieldAlign(1)
        public String electronicCommerceIndicator;
        @FieldAlign(3)
        public String merchantCountryCode;
        @FieldAlign(8)
        public String pointOfSaleInteractionTerminalIdentifier;
        @FieldAlign(15)
        public String merchantTaxIdentifier;
        @FieldAlign(1)
        public String additionalInformationIndicator;
        @FieldAlign(14)
        public String merchantTelephoneNumber;
        @FieldAlign(4)
        public String departmentCode;
        @FieldAlign(1)
        public String merchantAdditionalDataIndicator;
        @FieldAlign(4) 
        public String merchantStoreNumber;
        @FieldAlign(6) 
        public String merchantDepositDate;
        @FieldAlign(2) 
        public String reserved1;
        @FieldAlign(8) 
        public String controlSequenceNumber;
        @FieldAlign(1) 
        public String reserved2;
        @FieldAlign(15) 
        public String alternateTotalNetDepositAmount;
        @FieldAlign(1) 
        public String convertCurrencyIndicator;
        @FieldAlign(10) 
        public String amexOptBlueServiceEstablishmentNumber;
        @FieldAlign(10) 
        public String reserved3;
        @FieldAlign(15) 
        public String merchantDefinedConversionRate;
        @FieldAlign(1) 
        public String discoverMapOverrideFlag;
        @FieldAlign(6)
        public String frontEndBin;
        @FieldAlign(12) 
        public String frontEndMid;
        @FieldAlign(17) 
        public String reserved4;
        @FieldAlign(1) 
        public String amexOptBlueParticipationIndicator;
        @FieldAlign(13)
        public String reserved5;

        public MerchantHeader(int sequenceNumber, String merchantAccountNumber, String netDepositAmounts) {
                this.sequenceNumber = sequenceNumber;
                this.merchantAccountNumber = merchantAccountNumber;
                this.netDepositAmounts = netDepositAmounts;
        }
        public static class Builder{
                private String merchantAccountNumber;
                private String netDepositAmounts;

                public Builder setMerchantAccountNumber(String merchantAccountNumber){
                        this.merchantAccountNumber = merchantAccountNumber;
                        return this;
                }
                public Builder setNetDepositAmounts(String netDepositAmounts){
                        this.netDepositAmounts = netDepositAmounts;
                        return this;
                }
                public static MerchantHeader build(int sequenceNumber){
                        return new MerchantHeader(sequenceNumber);
                }
        }
}
