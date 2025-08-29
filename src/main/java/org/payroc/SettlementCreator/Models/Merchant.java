package org.payroc.SettlementCreator.Models;

import org.payroc.SettlementCreator.TSYS.D256.Models.MerchantHeader;
import org.payroc.SettlementCreator.Helpers.NumbersExtensions;
import org.payroc.SettlementCreator.Helpers.SequenceGenerator;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Data
@Builder(access = AccessLevel.PUBLIC)
    public class Merchant {
    private final String className = "org.payroc.SettlementCreator.Models.Merchant";
    public String MID;
    public List<CardInterchange> cards;
    public List<TSYSTransactionData> transactions;
    public List<FDCTransactionData> FDCTransactions;

    public String getInterchange(CardType cardType){
        Random rnd = new Random();
        List<String> interchanges = cards.stream()
                .filter(c -> c.getCardType() == cardType)
                .findFirst()
                .map(CardInterchange::getInterchanges)
                .orElse(Collections.emptyList());
        return interchanges.isEmpty() ? "00000" : interchanges.get(rnd.nextInt(interchanges.size()));
    }
    private List<TSYSTransactionData> getDebits() {
        return transactions.stream()
                .filter(i -> !i.isReversal)
                .collect(Collectors.toList());
    }
    private List<TSYSTransactionData> getCredits() {
        return transactions.stream()
                .filter(i -> i.isReversal)
                .collect(Collectors.toList());
    }
    public long getNetDepositAmount() {
        return this.getNetDebitDepositAmount() - this.getNetCreditDepositAmount();
    }

    public long getNetDebitDepositAmount() {
        return getDebits().stream().mapToLong(transaction -> (long) transaction.getTransactionAmount()).sum();
    };

    public long getNetCreditDepositAmount() {
        return getCredits().stream().mapToLong(transaction -> (long) transaction.getTransactionAmount()).sum();
    };

    public Integer getDebitsCount() {
        return getDebits().size();
    };

    public Integer getCreditsCount() {
        return getCredits().size();
    }
    public MerchantHeader createMerchantHeader(int sequenceNumber){
        return new MerchantHeader(
                sequenceNumber,
                this.MID,
                NumbersExtensions.netAmountOfBatchToString(this.getNetDepositAmount())
        );
    }
    public <T extends TSYSBaseRecord> List<T> createFinancialRecords(Class<T> tClass) {

        List<T> detailFinancialRecords = new ArrayList<>();
        for (TSYSTransactionData transaction : this.transactions) {
            try {
                detailFinancialRecords.add(
                        TSYSBaseRecord.getInstance(
                                tClass,
                                transaction,
                                SequenceGenerator.getNextSequenceNumber()
                        ));
            } catch (Exception e){
                throw new RuntimeException("Exception on method " + this
                        .className + ".createFinancialRecords(Class<T> tClass);\n" + e);
            }
        }
        return detailFinancialRecords;
    }
    public static Merchant.MerchantBuilder builder() {
        return new Merchant.MerchantBuilder();
    }
}
