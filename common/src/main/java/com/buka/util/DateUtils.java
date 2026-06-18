package com.buka.util;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class DateUtils {
    private static final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static LocalDateTime afterNowMinute(int minute) {
        return LocalDateTime.now().plusMinutes(minute);
    }

    public static String format(LocalDateTime localDateTime) {
        return dateTimeFormatter.format(localDateTime);
    }

    public static Date localDateTimeToDate(LocalDateTime localDateTime) {
        return new Date(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
    }

    public static String getTodayStartTime() {
        return dateFormatter.format(LocalDate.now());
    }

    public static String getMonthStartTime() {
        LocalDate now = LocalDate.now();
        return dateFormatter.format(LocalDate.of(now.getYear(), now.getMonth(), 1));
    }

    public static String getWeekStartTime() {
        LocalDate now = LocalDate.now();
        int week = now.getDayOfWeek().getValue();
        return dateFormatter.format(now.minusDays(week - DayOfWeek.MONDAY.getValue()));
    }
}
