package com.parichakra.nepalienglishdateconverter.dto;

public record DateConversionResult(
        String fromCalendar,
        String toCalendar,
        int fromYear,
        int fromMonth,
        int fromDay,
        int toYear,
        int toMonth,
        int toDay,
        String formattedDate
) {
}
