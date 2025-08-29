package org.payroc.SettlementCreator.Annotations.DateTimeFormat;

import org.payroc.SettlementCreator.Annotations.ValueEditor;

import java.lang.reflect.Field;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public class DateTimeFormatEditor implements ValueEditor<DateTimeFormat, String> {
    private String pattern;
    private static final Set<Class<?>> SUPPORTED_TYPES = new HashSet<>(Arrays.asList(
            LocalDateTime.class,
            LocalDate.class,
            LocalTime.class));

    @Override
    public void initialize(DateTimeFormat constraintAnnotation) {
        this.pattern = constraintAnnotation.value();
    }

    @Override
    public String editedValue(String originalValue, Field field) {
        Objects.requireNonNull(originalValue, "Original value cannot be null");
        Objects.requireNonNull(field, "Field cannot be null");

        Class<?> fieldType = field.getType();
        validateFieldType(fieldType);

        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);

            if (LocalDateTime.class.equals(fieldType)) {
                return LocalDateTime.parse(originalValue).format(formatter);
            }
            if (LocalDate.class.equals(fieldType)) {
                return LocalDate.parse(originalValue).format(formatter);
            }
            return LocalTime.parse(originalValue).format(formatter);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(
                    String.format("Failed to parse %s value '%s' (expected ISO format)",
                            fieldType.getSimpleName(), originalValue),
                    e);
        } catch (DateTimeException e) {
            throw new IllegalArgumentException(
                    String.format("Failed to format %s value '%s' with pattern '%s'",
                            fieldType.getSimpleName(), originalValue, pattern),
                    e);
        }
    }
    private void validateFieldType(Class<?> fieldType) {
        if (!SUPPORTED_TYPES.contains(fieldType)) {
            throw new IllegalArgumentException(
                    String.format("Field type must be one of %s, but was: %s",
                            SUPPORTED_TYPES.stream()
                                    .map(Class::getSimpleName)
                                    .collect(Collectors.joining(", ")),
                            fieldType.getName()));
        }
    }
}
