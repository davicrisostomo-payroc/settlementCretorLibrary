package org.payroc.SettlementCreator.Annotations.FixedLength;


import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.Getter;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Map;

public class FixedLengthValidator implements ConstraintValidator<FixedLength, Object> {
    @Getter private int length;
    @Getter private String message = "Field length has to be exactly %s";

    @Override
    public void initialize(FixedLength fixedLength) {
        this.length = Math.abs(fixedLength.value());
    }
    @Override
    public boolean isValid(Object value, ConstraintValidatorContext context){

        if ( value == null || getLength(value) != this.length ) {
            this.message = String.format(
                    this.message,
                    this.length
            );
            setViolationMessage(context);
            return false;
        }
        return true;
    }
    private int getLength(Object value){
        if (value instanceof String) {
            return ((String) value).length();
        } else if (value instanceof Integer) {
          return ((Integer) value).toString().length();
        } else if (value instanceof Collection<?>) {
            return ((Collection<?>) value).size();
        } else if (value instanceof Map<?, ?>) {
            return ((Map<?, ?>) value).size();
        } else if (value.getClass().isArray()) {
            return Array.getLength(value);
        }
        throw new IllegalArgumentException("Unsupported value type: " + value.getClass());
    }
    private void setViolationMessage(ConstraintValidatorContext context){
        context.disableDefaultConstraintViolation();
        context.buildConstraintViolationWithTemplate(this.message).addConstraintViolation();
    }
}
