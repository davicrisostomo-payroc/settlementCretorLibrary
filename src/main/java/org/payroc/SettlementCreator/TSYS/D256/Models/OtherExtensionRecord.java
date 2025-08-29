package org.payroc.SettlementCreator.TSYS.D256.Models;

import org.payroc.SettlementCreator.Annotations.FieldAlign.AlignMode;
import org.payroc.SettlementCreator.Annotations.FieldAlign.FieldAlign;
import lombok.Data;

@Data
public class OtherExtensionRecord {

    @FieldAlign(value = 7, padChar = '0')
    public Integer sequenceNumber;
    @FieldAlign(value = 4)
    public String transactionCode;
    @FieldAlign(5)
    public String formatIndicator;
    @FieldAlign(value = 240, alignMode = AlignMode.RIGHT)
    public String extensionData;

    private OtherExtensionRecord(Builder builder)
    {
        this.sequenceNumber = builder.sequenceNumber;
        this.formatIndicator = builder.formatIndicator;
        this.extensionData = builder.extensionData;
        this.transactionCode = builder.transactionCode;
    }
    public static class Builder{
        private int sequenceNumber;
        private String formatIndicator;
        private String extensionData;
        private String transactionCode;

        public Builder (int sequenceNumber){
            this.sequenceNumber = sequenceNumber;
        }
        public Builder setFormatIndicator(String formatIndicator){
            this.formatIndicator = formatIndicator;
            return this;
        }
        public Builder setExtensionData (String extensionData){
            this.extensionData = extensionData;
            return this;
        }
        public Builder setTransactionCode(String transactionCode){
            this.transactionCode = transactionCode;
            return this;
        }
        public OtherExtensionRecord build(){
            return new OtherExtensionRecord(this);
        }
    }
}
