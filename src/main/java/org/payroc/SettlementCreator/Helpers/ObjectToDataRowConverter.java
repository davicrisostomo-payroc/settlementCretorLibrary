package org.payroc.SettlementCreator.Helpers;

import org.payroc.SettlementCreator.Annotations.Editor;
import org.payroc.SettlementCreator.Annotations.ValueEditor;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

public class ObjectToDataRowConverter {

    private final String className = "org.payroc.SettlementCreator.Helpers.ObjectToDataRowConverter";
    private Object data;
    private Field[] fields;
    public ObjectToDataRowConverter(Object object){
        this.data = object;
        this.fields = object.getClass().getDeclaredFields();
    }
    public String getRowFromFieldValues(){
        StringBuilder dataRow = new StringBuilder();
        for(Field field : fields) dataRow.append(getValueToAssign(field));
        return dataRow.toString();
    }
    private String getValueToAssign(Field field){
       String fieldOriginalValue = getFieldOriginalValue(field);
       Annotation[] annotations = field.getDeclaredAnnotations();
        for(Annotation annotation: annotations){
            Editor editor = annotation.annotationType().getAnnotation(Editor.class);
            if (editor==null) return fieldOriginalValue;

            try {
                ValueEditor<Annotation, Object> editorInstance = getInitializedEditorInstance(editor, annotation);
                assert editorInstance != null;
                return editorInstance.editedValue(fieldOriginalValue, field).toString();
            } catch(IllegalArgumentException e){
                throw new IllegalArgumentException(
                        "Exception on method " + this.className + ".getValueToAssign(Field field);\n" +
                        field.getDeclaringClass()+":"+field.getName()+":"+e.getMessage());
            }
        }
        return fieldOriginalValue;
    }
    private String getFieldOriginalValue(Field field){
        Object value = null;
        try {
            field.setAccessible(true);
            value = field.get(this.data);
        } catch (IllegalAccessException e){
            e.printStackTrace();
            System.exit(0);
        }
        return (value != null) ? value.toString() : "";
    }
    private ValueEditor<Annotation, Object> getInitializedEditorInstance(Editor editor, Annotation annotation){
        Class<? extends ValueEditor<?, ?>> valueEditorClass = editor.editedBy();
        try {
            @SuppressWarnings("unchecked")
            ValueEditor<Annotation, Object> editorInstance = (ValueEditor<Annotation, Object>) valueEditorClass
                    .getDeclaredConstructor()
                    .newInstance();
            editorInstance.initialize(annotation);
            return editorInstance;
        } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException | InstantiationException e){
            e.printStackTrace();
        }
        return null;
    }
}
