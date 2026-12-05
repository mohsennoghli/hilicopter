package ir.negahdar.heli.dto;

import ir.negahdar.heli.model.RecurringDefectStatus;

import java.time.LocalDate;

public record RecurringDefectDto(
        Long id,
        Long defectId,
        Long helicopterId,
        String ataChapter,
        String failureMode,
        Integer occurrenceCount,
        Integer flightSegmentsWindow,
        Boolean recurring,
        RecurringDefectStatus status,
        LocalDate createdDate) {
}
