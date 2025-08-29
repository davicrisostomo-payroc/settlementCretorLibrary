package org.payroc.SettlementCreator.Annotations.FieldAlign;

import org.apache.commons.lang3.StringUtils;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class FieldAlignValidator implements ConstraintValidator<FieldAlign, String> {
    private int length;
    private AlignMode AlignMode;
    private char padChar;

    @Override
    public void initialize(FieldAlign constraintAnnotation) {
        this.length = constraintAnnotation.value();
        this.AlignMode = constraintAnnotation.alignMode();
        this.padChar = constraintAnnotation.padChar();
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext constraintValidatorContext) {
        if (value != null && value.length() > this.length) return false;

        value = this.AlignMode == AlignMode.getLeft() ?
                StringUtils.leftPad(value, this.length, this.padChar) :
                StringUtils.rightPad(value, this.length, this.padChar);

        return true;
    }
}
