package org.payroc.SettlementCreator.Models;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
public abstract class TSYSFileBuilder extends SettlementFileBuilder<TSYSTransactionData>{
    protected String fileName;
    protected StringBuilder fileRecords = new StringBuilder();


    protected abstract String getFileName();
    protected abstract void writeRecordsToMemory(List<TSYSTransactionData> transactions);
    protected abstract <E extends TSYSBaseRecord> List<E> getTSYSBaseRecords (Merchant merchant);
    protected abstract void appendMerchantRecords(List<TSYSTransactionData> transactions);
    protected <E extends TSYSBaseRecord> void appendTSYSBaseRecords(List<E> TSYSBaseRecords){
        TSYSBaseRecords.forEach( TSYSBaseRecord -> appendRecordData(TSYSBaseRecord));
    }
}
