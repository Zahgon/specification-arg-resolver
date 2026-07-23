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

import java.sql.Timestamp;
import java.time.*;
import java.util.Calendar;
import java.util.Date;
import static java.time.temporal.ChronoUnit.DAYS;
import static java.util.Calendar.DATE;

@SuppressWarnings("unchecked")
public abstract class DateTimeUtils {

    public static <T> T startOfDay(Object dateObject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T startOfNextDay(Object dateObject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Calendar atStartOfDayFor(Calendar calendar) {
        Calendar startOfDayCalendar = Calendar.getInstance();
        startOfDayCalendar.setTime(calendar.getTime());
        startOfDayCalendar.set(Calendar.HOUR_OF_DAY, 0);
        startOfDayCalendar.set(Calendar.MINUTE, 0);
        startOfDayCalendar.set(Calendar.SECOND, 0);
        startOfDayCalendar.set(Calendar.MILLISECOND, 0);
        return startOfDayCalendar;
    }

    private static LocalDateTime atStartOfDayFor(LocalDateTime date) {
        return LocalDateTime.of(date.getYear(), date.getMonthValue(), date.getDayOfMonth(), 0, 0, 0, 0);
    }

    private static OffsetDateTime atStartOfDayFor(OffsetDateTime date) {
        return OffsetDateTime.of(date.getYear(), date.getMonthValue(), date.getDayOfMonth(), 0, 0, 0, 0, date.getOffset());
    }
}
