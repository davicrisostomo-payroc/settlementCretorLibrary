package org.payroc.SettlementCreator.FDC;

import org.payroc.SettlementCreator.FDC.Models.OmahaAuthSettleBatchRecord;
import org.payroc.SettlementCreator.FDC.Models.OmahaAuthSettleDetailRecordRow;
import org.payroc.SettlementCreator.FDC.Models.OmahaAuthSettleHeaderRecord;
import org.payroc.SettlementCreator.FDC.Models.OmahaAuthSettleTrailerRecord;
import org.payroc.SettlementCreator.Helpers.MerchantTransactionHelper;
import org.payroc.SettlementCreator.Models.FDCFileBuilder;
import org.payroc.SettlementCreator.Models.FDCTransactionData;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class OmahaSettlePinDebitFileBuilder extends FDCFileBuilder {
    private LocalDate batchDate;
    public OmahaSettlePinDebitFileBuilder(LocalDate batchDate){
        this.batchDate = batchDate;
    }
    protected String getFileName(){
        return String.format( "OMAP.PINDEBIT.SETTLMNT.%s.%s.TXT", getDate(), getTime() );
    }
    protected String getDate(){
        return this.batchDate.format(DateTimeFormatter.ofPattern("MMddyyyy"));
    }
    protected String getTime(){
        return LocalTime.now().toString().replaceAll(":","").substring(0,6);
    }
    public void writeRecordsToMemory(List<FDCTransactionData> transactions){
        super.appendRecordData(OmahaAuthSettleHeaderRecord.Create(this.batchDate));
        this.appendMerchantRecords(transactions);
    }
    protected void appendMerchantRecords(List<FDCTransactionData> transactions){
        MerchantTransactionHelper.groupTransactionsPerMerchantId(transactions).forEach(
                (merchantId, transactionGroup) -> {
                    super.appendRecordData(this.getBatchHeader(transactionGroup));
                    this.appendDetailRecordRow(transactionGroup);
                }
        );
        super.appendRecordData((OmahaAuthSettleTrailerRecord.Create(transactions.size(), this.batchDate)));
    }
    private OmahaAuthSettleBatchRecord getBatchHeader(List<FDCTransactionData> transactionGroup){
        FDCTransactionData first_transaction = transactionGroup.get(0);
        OmahaAuthSettleBatchRecord batchHeader = OmahaAuthSettleBatchRecord.Create(first_transaction, this.batchDate);
        String amount = this.getAmount(transactionGroup);
        batchHeader.amount = amount;
        batchHeader.hostAmount = amount;
        batchHeader.merchantId = first_transaction.getMerchantId();
        return batchHeader;
    }
    protected String getAmount(List<FDCTransactionData> transactions){
        BigDecimal amount = BigDecimal.ZERO;
        for (FDCTransactionData transaction : transactions) {
            amount = (transaction.transactionTypeCode == "2") ?
                    amount.subtract(new BigDecimal (transaction.getCaptureAmount().trim())) :
                    amount.add(new BigDecimal(transaction.getCaptureAmount().trim()));
        }
        return amount.toString().replace("-","");
    }
    protected void appendDetailRecordRow(List<FDCTransactionData> transactions){
        transactions.forEach( transaction -> super.appendRecordData(OmahaAuthSettleDetailRecordRow.Create(transaction)));
    }
}
