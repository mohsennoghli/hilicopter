package ir.negahdar.heli.defect.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record DeferredFaultDto(
        Long id,
        Long defectId,
        String defectTitle,
        String reasonForDelay,
        String authorisedBy,
        LocalDate authorisationDate,
        LocalDate reEnterByDate,
        Long reEnteredFaultId,
        DeferredFaultStatus status,
        LocalDateTime createdAt,
        LocalDate observedDate,
        LocalDate transferredDate,
        LocalDate returnDate,
        String transferredBy,
        DeferredReasonType reasonType) {
}
