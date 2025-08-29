package org.payroc.SettlementCreator.Annotations.FieldAlign;

import org.payroc.SettlementCreator.Annotations.Editor;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@Editor(editedBy = FieldAlignEditor.class)
public @interface FieldAlign {
    String message() default "";
    int value();
    char padChar() default ' ';
    AlignMode alignMode() default AlignMode.LEFT;
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
