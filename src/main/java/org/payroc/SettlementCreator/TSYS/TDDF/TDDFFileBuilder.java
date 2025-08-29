package org.payroc.SettlementCreator.TSYS.TDDF;

import org.payroc.SettlementCreator.Helpers.MerchantTransactionHelper;
import org.payroc.SettlementCreator.Helpers.SequenceGenerator;
import org.payroc.SettlementCreator.Models.Merchant;
import org.payroc.SettlementCreator.Models.TSYSFileBuilder;
import org.payroc.SettlementCreator.Models.TSYSTransactionData;
import org.payroc.SettlementCreator.TSYS.TDDF.Models.BatchHeader;
import org.payroc.SettlementCreator.TSYS.TDDF.Models.DetailTransactionRecord;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class TDDFFileBuilder extends TSYSFileBuilder {
    
    private LocalDate batchDate;

    public TDDFFileBuilder(LocalDate batchDate){
        this.batchDate = batchDate;
    }
    @Override
    protected String getFileName() {
        return String.format( "B7508TDDF.%s.113053", this.batchDate.format(DateTimeFormatter.ofPattern("yyyyMMdd")) );
    }
    @Override
    public void writeRecordsToMemory(List<TSYSTransactionData> transactions) {
        this.appendMerchantRecords(transactions);
    }
    @Override
    protected void appendMerchantRecords(List<TSYSTransactionData> transactions) {
        MerchantTransactionHelper.groupTransactionsPerMerchantId(transactions).forEach(
                (merchantId, transactionGroup) -> {
                    Merchant merchant = Merchant.builder().MID(merchantId).transactions(transactionGroup).build();
                    super.appendRecordData(this.getBatchHeader(merchant));
                    super.appendTSYSBaseRecords(this.getTSYSBaseRecords(merchant));
                }
        );
    }
    private BatchHeader getBatchHeader(Merchant merchant){
        return BatchHeader.create(SequenceGenerator.getNextSequenceNumber(),
                merchant.MID,
                merchant.getNetDepositAmount(),
                this.batchDate);
    }
    @SuppressWarnings("unchecked")
    @Override
    protected List<DetailTransactionRecord> getTSYSBaseRecords(Merchant merchant) {
        return merchant.createFinancialRecords(DetailTransactionRecord.class);
    }
}