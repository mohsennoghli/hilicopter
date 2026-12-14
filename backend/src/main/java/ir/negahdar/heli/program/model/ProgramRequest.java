package ir.negahdar.heli.program.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Create a -16 program from an activity card, for one aircraft.
 *  Selective by design: the caller picks one card and one aircraft;
 *  there is no bulk or automatic conversion. Title defaults to the
 *  activity card's title when omitted. */
public record ProgramRequest(
        @NotNull Long assetId,
        @NotNull Long activityCardId,
        @Size(max = 200) String title,
        BigDecimal intervalHours,
        Integer intervalCycles,
        Integer intervalDays,
        BigDecimal lastDoneHours,
        LocalDate lastDoneDate,
        BigDecimal nextDueHours,
        LocalDate nextDueDate) {
}
