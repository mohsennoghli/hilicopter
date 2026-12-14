package ir.negahdar.heli.program.model;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Editable fields of a form -18 inspection (CH-04). Only the reference,
 * the frequency, the visit type and the last-time / next-due fields can be
 * changed: the asset, the inspection item, the title, the description and
 * the status are NOT part of this request — sending them changes nothing.
 * Changing the due time of an inspection whose due has passed additionally
 * needs dueChangeAuthorization (CH-05).
 */
public record InspectionUpdateRequest(
        String referenceCode,
        BigDecimal intervalHours,
        Integer intervalDays,
        Integer frequencyWeek,
        Integer frequencyMonth,
        Integer frequencyYear,
        LocalDate lastDoneDate,
        LocalDate nextDueDate,
        BigDecimal nextDueHours,
        Integer nextDueLanding,
        String engineSerial,
        String dueChangeAuthorization,
        String dueChangedBy,
        String visitType,
        BigDecimal pmpIntervalHours) {
}
