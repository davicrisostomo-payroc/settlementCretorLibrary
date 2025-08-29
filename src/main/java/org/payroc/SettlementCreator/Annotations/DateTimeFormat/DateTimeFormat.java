package org.payroc.SettlementCreator.Annotations.DateTimeFormat;

import org.payroc.SettlementCreator.Annotations.Editor;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD})
@Editor(editedBy = DateTimeFormatEditor.class)
public @interface DateTimeFormat {
    String value();
}
