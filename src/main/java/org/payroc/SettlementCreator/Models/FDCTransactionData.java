package org.payroc.SettlementCreator.Models;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;

@Data
@Builder(access = AccessLevel.PUBLIC)
public class FDCTransactionData implements Transaction {
    public String recordId;
    public String merchantId;
    public String authDate;
    public String authTime;
    public String transactionTypeCode;
    public String transactionStatusCode;
    public String humanReadableCardNum;
    public String encryptedCardNum;
    public String cardTypeCode;
    public String pinDebitIndicator;
    public String cardExpDate;
    public String captureAmount;
    public String cashBackAmount;
    public String originalAuthCode;
    public String authCode;
    public String authAmount;
    public String batchNum;
    public String revisionCode;
    public String transId;
    public String bankNetRefNum;
    public String cardEntryMethodCode;
    public String captureMethodCode;
    public String avsResponseCode;
    public String cvv2Code;
    public String cvv2ResponseCode;
    public String sequenceNum;
    public String terminalId;
    public String authSourceCode;
    public String prevTransactionDate;
    public String prevTransactionTime;
    public String traceId;
    public String offlineIndicator;
    public String deleted;

    public static FDCTransactionDataBuilder builder() {
        return new FDCTransactionDataBuilder();
    }
}
