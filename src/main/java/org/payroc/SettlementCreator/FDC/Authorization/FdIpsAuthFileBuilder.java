package org.payroc.SettlementCreator.FDC.Authorization;

import org.payroc.SettlementCreator.FDC.Models.AuthSettleDetailRecordRow;
import org.payroc.SettlementCreator.FDC.Models.AuthSettleHeaderRecord;
import org.payroc.SettlementCreator.FDC.Models.AuthSettleTrailerRecord;
import org.payroc.SettlementCreator.FDC.Models.FDCFileType;
import org.payroc.SettlementCreator.Helpers.MerchantTransactionHelper;
import org.payroc.SettlementCreator.Models.FDCFileBuilder;
import org.payroc.SettlementCreator.Models.FDCTransactionData;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class FdIpsAuthFileBuilder extends FDCFileBuilder {
    private final String fileBaseName;
    private final String recordSenderId;
    private LocalDate batchDate;
    private FdIpsAuthFileBuilder(String fileBaseName, String recordSenderId, LocalDate batchDate){
        this.fileBaseName = fileBaseName;
        this.recordSenderId = recordSenderId;
        this.batchDate = batchDate;
    }
    @Override
    protected String getFileName() {
        return String.format( this.fileBaseName, getDate(), getTime() );
    }
    protected String getDate(){
        return this.batchDate.format(DateTimeFormatter.ofPattern("MMddyyyy"));
    }
    protected String getTime(){
        return LocalTime.now().toString().replaceAll(":","").substring(0,6);
    }
    @Override
    protected void writeRecordsToMemory(List<FDCTransactionData> transactions) {
        super.appendRecordData(AuthSettleHeaderRecord.Create(this.recordSenderId, this.batchDate));

        MerchantTransactionHelper.groupTransactionsPerMerchantId(transactions).forEach(
                (merchant, transactionGroup)->{
                    transactionGroup.forEach(t ->super.appendRecordData(AuthSettleDetailRecordRow.create(t)));
                });
        super.appendRecordData(AuthSettleTrailerRecord.Create(transactions.size(), this.batchDate));
    }

    public static FdIpsAuthFileBuilder getInstance(FDCFileType fileType, LocalDate batchDate){
        if (FDCFileType.BuyPass == fileType)
            return new FdIpsAuthFileBuilder("FD.IPS.BUYPASS.AUTH.%s.%s.TXT", "FD-BUYPASS", batchDate);
        if (FDCFileType.Card == fileType)
            return new FdIpsAuthFileBuilder("FD.IPS.CARD.AUTH.%s.%s.TXT", "FD-CARD", batchDate);
        if (FDCFileType.Compass == fileType)
            return new FdIpsAuthFileBuilder("FD.IPS.COMPASS.AUTH.%s.%s.TXT", "FD-COMPASS", batchDate);
        if (FDCFileType.Nash == fileType)
            return new FdIpsAuthFileBuilder("FD.IPS.NASH.AUTH.%s.%s.TXT", "FD-NASH", batchDate);
        return new FdIpsAuthFileBuilder("%s", " ", batchDate);
    }
}
