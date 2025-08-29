package org.payroc.SettlementCreator.Annotations;

import java.lang.annotation.*;

@Documented
@Target({ElementType.ANNOTATION_TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface Editor {
    Class<? extends ValueEditor<?, ?>> editedBy();
}
