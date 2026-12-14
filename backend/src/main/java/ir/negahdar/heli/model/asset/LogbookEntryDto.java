package ir.negahdar.heli.model.asset;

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
