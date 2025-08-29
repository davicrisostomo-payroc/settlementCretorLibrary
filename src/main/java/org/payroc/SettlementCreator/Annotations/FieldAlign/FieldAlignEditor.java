package org.payroc.SettlementCreator.Annotations.FieldAlign;

import org.payroc.SettlementCreator.Annotations.ValueEditor;

import java.lang.reflect.Field;

public class FieldAlignEditor implements ValueEditor<FieldAlign, String> {

    private AlignMode alignMode;
    private int length;
    private char padChar;

    @Override
    public void initialize(FieldAlign fieldAlign) {
        this.alignMode = fieldAlign.alignMode();
        this.length = fieldAlign.value();
        this.padChar = fieldAlign.padChar();
    }
    @Override
    public String editedValue(String originalValue, Field field) {
        if (this.length < originalValue.length()) {
            throw new IllegalArgumentException(
                    String.format("Field length is %s. Value length, %s", this.length, originalValue.length()
                    ));
        }
        return this.alignMode.getAlignedString(
                originalValue,
                this.length,
                this.padChar);
    }
}
