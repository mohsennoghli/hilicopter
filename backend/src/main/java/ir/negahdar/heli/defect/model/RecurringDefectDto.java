package ir.negahdar.heli.defect.model;

import java.time.LocalDate;

public record RecurringDefectDto(
        Long id,
        Long defectId,
        Long assetId,
        String ataChapter,
        String failureMode,
        Integer occurrenceCount,
        Integer flightSegmentsWindow,
        Boolean recurring,
        RecurringDefectStatus status,
        LocalDate createdDate) {
}
