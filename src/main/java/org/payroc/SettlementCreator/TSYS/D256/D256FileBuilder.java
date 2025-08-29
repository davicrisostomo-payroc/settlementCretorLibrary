package org.payroc.SettlementCreator.TSYS.D256;

import org.payroc.SettlementCreator.Helpers.MerchantTransactionHelper;
import org.payroc.SettlementCreator.Helpers.SequenceGenerator;
import org.payroc.SettlementCreator.Models.Merchant;
import org.payroc.SettlementCreator.Models.TSYSFileBuilder;
import org.payroc.SettlementCreator.Models.TSYSTransactionData;
import org.payroc.SettlementCreator.TSYS.D256.Models.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class D256FileBuilder extends TSYSFileBuilder {
    public boolean enhancedD256 = false;
    private LocalDate batchDate;
    private final D256FileSummary d256FileSummary = new D256FileSummary();

    public D256FileBuilder(LocalDate batchDate){
        this.batchDate = batchDate;
    }
    public D256FileBuilder(LocalDate batchDate, boolean enhancedD256){
        this.batchDate = batchDate;
        this.enhancedD256 = enhancedD256;
    }
    public void setEnhancedD256(boolean enhance){
        this.enhancedD256 = enhance;
    }
    @Override
    public String getFileName() {
        return String.format( "B7508CY5.%s.113053", this.batchDate.format(DateTimeFormatter.ofPattern("yyyyMMdd")) );
    }
    public void writeRecordsToMemory (List<TSYSTransactionData> transactions){
        super.appendRecordData(TransmissionHeader.Create(SequenceGenerator.getNextSequenceNumber()));
        super.appendRecordData(BatchHeader.create(SequenceGenerator.getNextSequenceNumber()));
        this.appendMerchantRecords(transactions);
        super.appendRecordData(this.d256FileSummary.createBatchTrailer(SequenceGenerator.getNextSequenceNumber()));
        super.appendRecordData(this.d256FileSummary.createTransmissionTrailer(SequenceGenerator.getNextSequenceNumber()));
    }
    @Override
    protected void appendMerchantRecords(List<TSYSTransactionData> transactions){
        MerchantTransactionHelper.groupTransactionsPerMerchantId(transactions).forEach(
                (merchantId, transactionGroup) -> {
                    Merchant merchant = Merchant.builder().MID(merchantId).transactions(transactionGroup).build();
                    this.updateD256FileSummary(merchant);
                    super.appendRecordData(merchant.createMerchantHeader(SequenceGenerator.getNextSequenceNumber()));
                    if (this.enhancedD256) this.appendEnhancedRecords(this.getTSYSBaseRecords(merchant));
                    else super.appendTSYSBaseRecords(this.getTSYSBaseRecords(merchant));
                }
        );
    }
    private void updateD256FileSummary(Merchant merchant){
        d256FileSummary.totalBatchDebitAmount += merchant.getNetDebitDepositAmount();
        d256FileSummary.totalBatchCreditAmount += merchant.getNetCreditDepositAmount();
        d256FileSummary.numberOfDebits += merchant.getDebitsCount();
        d256FileSummary.numberOfCredits += merchant.getCreditsCount();
    }
    private void appendEnhancedRecords(List<DetailFinancialRecord> detailFinancialRecords){
        detailFinancialRecords.forEach( detailFinancialRecord -> {
            super.appendRecordData(detailFinancialRecord);
            super.appendRecordData(getGeneralExtensionsRecords(detailFinancialRecord.transactionCode));
            super.appendRecordData(getOtherExtensionRecord(detailFinancialRecord.transactionCode));
        });
    }
    @Override
    protected List<DetailFinancialRecord> getTSYSBaseRecords(Merchant merchant){
        return merchant.createFinancialRecords(DetailFinancialRecord.class);
    }
    private GeneralExtensionRecord getGeneralExtensionsRecords(String transactionCode) {
        return new GeneralExtensionRecord.Builder(
                SequenceGenerator.getNextSequenceNumber())
                .setPointOfSaleDataCode("Code1")
                .setCardExpiryDate("0623")
                .setAddressVerificationServiceResponseCode("P")
                .setTransactionCode(transactionCode)
                .setFormatIndicator("EXT**")
                .build();
    }
    private OtherExtensionRecord getOtherExtensionRecord(String transactionCode){
        return new OtherExtensionRecord.Builder(SequenceGenerator.getNextSequenceNumber())
                .setExtensionData("ExtensionData")
                .setFormatIndicator("EMVC1")
                .setTransactionCode(transactionCode)
                .build();
    }
}
