package org.payroc.SettlementCreator.Helpers;

import org.payroc.SettlementCreator.Models.Transaction;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class MerchantTransactionHelper {
    public static <T extends Transaction> HashMap<String, List<T>> groupTransactionsPerMerchantId(List<T> transactions){
        HashMap<String,List<T>> merchantTransactions = new HashMap<>();
        transactions.forEach( transaction -> {
            if(!merchantTransactions.containsKey(transaction.getMerchantId())) {
                merchantTransactions.put(transaction.getMerchantId(), new ArrayList<T>());
            }
            merchantTransactions.get(transaction.getMerchantId()).add(transaction);
        });
        return merchantTransactions;
    }
}
