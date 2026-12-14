package ir.negahdar.heli.model.asset;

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
