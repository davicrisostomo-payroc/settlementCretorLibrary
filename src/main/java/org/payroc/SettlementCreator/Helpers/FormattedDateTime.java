package org.payroc.SettlementCreator.Helpers;

import lombok.Getter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
@Deprecated
public class FormattedDateTime {
    private final String className = "org.payroc.SettlementCreator.Helpers.FormattedDateTime";
    private String pattern;
    @Getter
    private LocalDateTime dateTime;
    public FormattedDateTime(String pattern, LocalDateTime dateTime){
        this.setDateTime(dateTime);
        this.setPattern(pattern);
    }
    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public void setPattern(String pattern){
        this.pattern = pattern;
        try {
            this.toString();
        } catch (DateTimeParseException d) {
            throw new RuntimeException("Exception on method " + this.className + ".setDateTime(String pattern);\n" +
                    "Invalid pattern provided: " + pattern);
        }
    }
    @Override
    public String toString(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        return dateTime.format(formatter);
    }
}
