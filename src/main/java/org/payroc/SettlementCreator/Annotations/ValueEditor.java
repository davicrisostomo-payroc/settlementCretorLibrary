package org.payroc.SettlementCreator.Annotations;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;

public interface ValueEditor<A extends Annotation, T> {
    default void initialize(A constraintAnnotation) {
    }

    T editedValue(T originalValue, Field field);
}
