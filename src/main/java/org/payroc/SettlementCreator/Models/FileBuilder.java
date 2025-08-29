package org.payroc.SettlementCreator.Models;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public interface FileBuilder <T> {
    public String build(List<T> records, String outputFolder) throws IOException;
}
