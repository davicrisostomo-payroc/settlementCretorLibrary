package org.payroc.SettlementCreator.TSYS.DDF;

import org.payroc.SettlementCreator.Models.TSYSFileBuilder;
import org.payroc.SettlementCreator.Models.TSYSTransactionData;
import org.payroc.SettlementCreator.TSYS.DDF.Models.BatchHeader;
import org.payroc.SettlementCreator.TSYS.DDF.Models.DetailTransactionRecord;
import org.payroc.SettlementCreator.TSYS.DDF.Models.TransmissionHeader;
import org.payroc.SettlementCreator.TSYS.DDF.Models.TransmissionTrailer;
import org.payroc.SettlementCreator.Helpers.MerchantTransactionHelper;
import org.payroc.SettlementCreator.Helpers.SequenceGenerator;
import org.payroc.SettlementCreator.Models.Merchant;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class DDFFileBuilder extends TSYSFileBuilder {

    private LocalDate batchDate;

    public DDFFileBuilder(LocalDate batchDate){
        this.batchDate = batchDate;
    }
    @Override
    protected String getFileName() {
        return String.format( "B7508DDF.%s.113053", this.batchDate.format(DateTimeFormatter.ofPattern("yyyyMMdd")) );
    }
    @Override
    public void writeRecordsToMemory(List<TSYSTransactionData> transactions) {
        super.appendRecordData(new TransmissionHeader.Builder().build(SequenceGenerator.getNextSequenceNumber(), this.batchDate));
        this.appendMerchantRecords(transactions);
        super.appendRecordData(TransmissionTrailer.create(SequenceGenerator.getNextSequenceNumber()));
    }
    @Override
    protected void appendMerchantRecords(List<TSYSTransactionData> transactions) {
        MerchantTransactionHelper.groupTransactionsPerMerchantId(transactions).forEach(
                (merchantId, transactionGroup) -> {
                    super.appendRecordData(BatchHeader.create(SequenceGenerator.getNextSequenceNumber(), merchantId, this.batchDate));
                    super.appendTSYSBaseRecords(this.getTSYSBaseRecords(this.getMerchant(merchantId, transactionGroup)));
                }
        );
    }
    private Merchant getMerchant(String merchantId, List<TSYSTransactionData> transactions){
        return Merchant.builder().MID(merchantId).transactions(transactions).build();
    }
    @Override
    protected List<DetailTransactionRecord> getTSYSBaseRecords(Merchant merchant) {
        return merchant.createFinancialRecords(DetailTransactionRecord.class);
    }
}
