package ir.negahdar.heli.dto;

import ir.negahdar.heli.model.HistoricalRecordType;

import java.math.BigDecimal;
import java.time.LocalDate;

public record HistoricalRecordDto(
        Long id,
        Long partId,
        HistoricalRecordType recordType,
        LocalDate eventDate,
        String description,
        BigDecimal hoursAtEvent,
        Integer cyclesAtEvent,
        String reference) {
}
