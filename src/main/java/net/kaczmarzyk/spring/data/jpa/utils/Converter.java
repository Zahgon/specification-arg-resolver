/*
 * Copyright 2014-2026 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package net.kaczmarzyk.spring.data.jpa.utils;

import net.kaczmarzyk.spring.data.jpa.web.annotation.OnTypeMismatch;
import org.springframework.core.convert.ConversionService;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.time.temporal.ChronoField;
import java.util.*;
import java.util.function.BiFunction;
import static java.util.Objects.nonNull;

/**
 * @author Tomasz Kaczmarzyk
 */
@SuppressWarnings("unchecked")
public final class Converter {

    public static class ValuesRejectedException extends IllegalArgumentException {

        private static final long serialVersionUID = 1L;

        private Collection<String> rejectedValues;

        public ValuesRejectedException(Collection<String> rejectedValues, String message) {
            super(message);
            this.rejectedValues = rejectedValues;
        }

        public Collection<String> getRejectedValues() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class ValueRejectedException extends IllegalArgumentException {

        private static final long serialVersionUID = 1L;

        private String rejectedValue;

        public ValueRejectedException(String rejectedValue, String message) {
            this(rejectedValue, message, null);
        }

        public ValueRejectedException(String rejectedValue, String message, Exception cause) {
            super(message, cause);
            this.rejectedValue = rejectedValue;
        }

        public String getRejectedValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static Map<Class<?>, String> DEFAULT_DATE_FORMATS = new HashMap<>();

    static {
        DEFAULT_DATE_FORMATS.put(Date.class, "yyyy-MM-dd");
        DEFAULT_DATE_FORMATS.put(LocalDate.class, "yyyy-MM-dd");
        DEFAULT_DATE_FORMATS.put(LocalDateTime.class, "yyyy-MM-dd\'T\'HH:mm:ss");
        DEFAULT_DATE_FORMATS.put(OffsetDateTime.class, "yyyy-MM-dd\'T\'HH:mm:ss.SSSXXX");
        DEFAULT_DATE_FORMATS.put(Instant.class, "yyyy-MM-dd\'T\'HH:mm:ss.SSSXXX");
        DEFAULT_DATE_FORMATS.put(Timestamp.class, "yyyy-MM-dd\'T\'HH:mm:ss.SSS\'Z\'");
    }

    private static BiFunction<Enum<?>, String, Boolean> enumMatcherCaseSensitive = (enumVal, rawValue) -> enumVal.name().equals(rawValue);

    private BiFunction<Enum<?>, String, Boolean> enumMatcherCaseInsensitive;

    private String dateFormat;

    private OnTypeMismatch onTypeMismatch;

    private ConversionService conversionService;

    private Converter(String dateFormat, OnTypeMismatch onTypeMismatch, ConversionService conversionService, Locale locale) {
        this.dateFormat = dateFormat;
        this.onTypeMismatch = onTypeMismatch;
        this.conversionService = conversionService;
        this.enumMatcherCaseInsensitive = (enumVal, rawValue) -> enumVal.name().toUpperCase(locale).equals(rawValue.toUpperCase(locale));
    }

    public <T> List<T> convert(List<String> values, Class<T> expectedClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> List<T> convert(List<String> values, Class<T> expectedClass, boolean ignoreCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T convert(String value, Class<T> expectedClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T convert(String value, Class<T> expectedClass, boolean ignoreCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isAssignableFromAnyOf(Class<?> expectedClass, Class<?>... candidates) {
        for (Class<?> candidate : candidates) {
            if (expectedClass.isAssignableFrom(candidate)) {
                return true;
            }
        }
        return false;
    }

    private LocalDate convertToLocalDate(String value) {
        String dateFormat = getDateFormat(LocalDate.class);
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(dateFormat);
            return LocalDate.parse(value, formatter);
        } catch (DateTimeParseException | IllegalArgumentException e) {
            throw new ValueRejectedException(value, "LocalDate format exception, expected format: " + dateFormat, e);
        }
    }

    private LocalDateTime convertToLocalDateTime(String value) {
        String dateFormat = getDateFormat(LocalDateTime.class);
        try {
            DateTimeFormatter formatter = formatterWithDefaultTime(dateFormat);
            return LocalDateTime.parse(value, formatter);
        } catch (DateTimeParseException | IllegalArgumentException e) {
            throw new ValueRejectedException(value, "LocalDateTime format exception, expected format: " + dateFormat, e);
        }
    }

    private Long convertToLong(String value) {
        try {
            return Long.valueOf(value);
        } catch (NumberFormatException e) {
            throw new ValueRejectedException(value, "number format exception", e);
        }
    }

    private Double convertToDouble(String value) {
        try {
            return Double.valueOf(value);
        } catch (NumberFormatException e) {
            throw new ValueRejectedException(value, "number format exception", e);
        }
    }

    private Character convertToChar(String value, boolean ignoreCase) {
        if (value.length() == 1) {
            return ignoreCase ? Character.toUpperCase(value.charAt(0)) : value.charAt(0);
        } else {
            throw new ValueRejectedException(value, "value is not a single character exception");
        }
    }

    private Float convertToFloat(String value) {
        try {
            return Float.valueOf(value);
        } catch (NumberFormatException e) {
            throw new ValueRejectedException(value, "number format exception", e);
        }
    }

    private BigDecimal convertToBigDecimal(String value) {
        try {
            return new BigDecimal(value);
        } catch (NumberFormatException e) {
            throw new ValueRejectedException(value, "number format exception", e);
        }
    }

    private Boolean convertToBoolean(String value, boolean ignoreCase) {
        var valueToParse = ignoreCase ? value.toLowerCase() : value;
        if ("true".equals(valueToParse)) {
            return true;
        } else if ("false".equals(valueToParse)) {
            return false;
        } else {
            throw new ValueRejectedException(value, "unparseable boolean");
        }
    }

    public String getDateFormat(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UUID convertToUUID(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OffsetDateTime convertToOffsetDateTime(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Instant convertToInstant(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <T> T convertToEnum(String value, Class<? extends Enum<?>> enumClass, Boolean ignoreCase) {
        BiFunction<Enum<?>, String, Boolean> enumMatcher = ignoreCase ? enumMatcherCaseInsensitive : enumMatcherCaseSensitive;
        for (Enum<?> enumVal : enumClass.getEnumConstants()) {
            if (enumMatcher.apply(enumVal, value)) {
                return (T) enumVal;
            }
        }
        throw new ValueRejectedException(value, "could not find value " + value + " for enum class " + enumClass.getSimpleName());
    }

    private Timestamp convertToTimestamp(String value) {
        String dateFormat = getDateFormat(Timestamp.class);
        try {
            validateDateFormat(dateFormat, value);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(dateFormat);
            Date parsedDate = simpleDateFormat.parse(value);
            return new Timestamp(parsedDate.getTime());
        } catch (Exception e) {
            throw new ValueRejectedException(value, "Timestamp format exception, expected format: " + dateFormat, e);
        }
    }

    private void validateDateFormat(String expectedDateFormatPattern, String date) throws DateTimeParseException {
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern(expectedDateFormatPattern).withResolverStyle(ResolverStyle.STRICT);
        dateFormatter.parse(date);
    }

    private DateTimeFormatter formatterWithDefaultTime(String dateFormat) {
        return new DateTimeFormatterBuilder().appendPattern(dateFormat).parseDefaulting(ChronoField.HOUR_OF_DAY, 0).parseDefaulting(ChronoField.MINUTE_OF_HOUR, 0).parseDefaulting(ChronoField.SECOND_OF_MINUTE, 0).parseDefaulting(ChronoField.NANO_OF_SECOND, 0).parseDefaulting(ChronoField.OFFSET_SECONDS, 0).toFormatter();
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Converter withDateFormat(String dateFormat, OnTypeMismatch onTypeMismatch, ConversionService conversionService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Converter withTypeMismatchBehaviour(OnTypeMismatch onTypeMismatch, ConversionService conversionService, Locale locale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
