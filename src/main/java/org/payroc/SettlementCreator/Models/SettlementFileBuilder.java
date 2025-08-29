package org.payroc.SettlementCreator.Models;

import org.payroc.SettlementCreator.Helpers.ObjectToDataRowConverter;

import java.io.IOException;
import java.util.List;

public abstract class SettlementFileBuilder <T extends Transaction> implements FileBuilder<T> {
    private StringBuilder fileRecords = new StringBuilder();
    FileCreator fileCreator;

    public final String build(List<T> transactions, String outputFolder) throws IOException {
        this.fileCreator = new FileCreator(this.getFileName(), outputFolder);
        this.writeRecordsToMemory(transactions);
        this.fileCreator.writeFile(this.fileRecords.toString().replaceAll("\\R$", ""));
        return fileCreator.getFileName();
    }
    protected abstract String getFileName();
    protected abstract void writeRecordsToMemory(List<T> transactions);
    protected void appendRecordData(Object obj) {
        ObjectToDataRowConverter converter = new ObjectToDataRowConverter(obj);
        String converted = converter.getRowFromFieldValues();
        this.fileRecords.append(converted);
        this.fileRecords.append(System.lineSeparator());
    }
}
