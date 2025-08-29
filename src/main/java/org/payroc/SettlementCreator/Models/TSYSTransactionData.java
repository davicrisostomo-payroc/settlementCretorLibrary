package org.payroc.SettlementCreator.Models;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.NonNull;

import java.time.LocalDateTime;

@Data
@Builder(access = AccessLevel.PUBLIC)
public class TSYSTransactionData implements Transaction{
    public Integer transactionAmount;
    public String accountNumber;
    public LocalDateTime transactionDate;
    public CardType cardType;
    public String acquirersInternalRefNumber;
    public Integer authorizationAmount;
    public String authorizationCode;
    public String transactionIdentifier;
    public String entryMethod;
    @NonNull
    public String merchantId;
    public String interchange;//visa mastercard charge us 1.50 for basis and 0.10 for txn fee
    public Boolean isReversal = false;
    public String interchangeBasisPoint;
    public String interchangePerItemFee;

    public static TSYSTransactionDataBuilder builder() {
        return new TSYSTransactionDataBuilder();
    }
}
