package org.payroc.SettlementCreator.Models;

import java.util.List;

public abstract class FDCFileBuilder  extends SettlementFileBuilder<FDCTransactionData>{
    FileCreator fileCreator;
    protected abstract String getFileName();
    protected abstract void writeRecordsToMemory(List<FDCTransactionData> transactions);
}