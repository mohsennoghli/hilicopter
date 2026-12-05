package ir.negahdar.heli.dto;

import ir.negahdar.heli.model.LogbookEntryType;

import java.math.BigDecimal;
import java.time.LocalDate;

public record LogbookEntryDto(
        Long id,
        LocalDate entryDate,
        LogbookEntryType entryType,
        String description,
        BigDecimal flightHours,
        Integer flightCycles,
        String crsReference,
        String createdBy) {
}
