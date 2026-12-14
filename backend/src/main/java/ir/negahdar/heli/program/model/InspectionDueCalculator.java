package ir.negahdar.heli.program.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

/**
 * Pure due-recomputation for form -18 completion (CH-11, decision 4, doc
 * §4-3-4 controls 7–8). One place, no Spring, no database — the complete
 * endpoint is the only caller.
 *
 * <p>Rules, hours (interval = the item's own interval_hours):</p>
 * <ul>
 *   <li>PMI / PMP — the next due is computed from the SCHEDULED grid, not
 *       the actual completion time: next = previous next_due + interval.
 *       Doing a PMI early does not shift the schedule. Worked example from
 *       the doc: PMP 300h / PMI 100h, PMI done at 90h, previous next_due
 *       100h → next 200h. If no previous next_due exists, the completion
 *       counts as the grid point at or above the done hours, and the next
 *       due is the following grid point: next = ceil(last_done / interval)
 *       * interval + interval (90h with a 100h interval → 100 + 100 = 200h).</li>
 *   <li>OCM / OTHER — the next due IS recomputed from the actual
 *       completion: next = last_done + interval. OCM is the only thing
 *       that moves the PMI/PMP schedule; OTHER follows the same simple rule.</li>
 * </ul>
 *
 * <p>Dates (interval = interval_days) follow the same logic, with one
 * difference: a date grid has no fixed origin, so a PMI/PMP with no
 * previous next_due_date yet establishes its grid at the first completion
 * (next = last_done_date + interval_days). With a previous date, the grid
 * rule applies (previous + interval_days). Week/month/year frequencies
 * are NOT recomputed here — only the hour and day dues move.</p>
 *
 * <p>When there is no interval to recompute from, the previous due is
 * returned unchanged.</p>
 */
public final class InspectionDueCalculator {

    private InspectionDueCalculator() {
    }

    public static BigDecimal nextDueHours(VisitType visitType, BigDecimal previousNextDueHours,
                                          BigDecimal lastDoneHours, BigDecimal intervalHours) {
        if (intervalHours == null || intervalHours.compareTo(BigDecimal.ZERO) <= 0
                || lastDoneHours == null) {
            return previousNextDueHours;
        }
        if (visitType == VisitType.PMI || visitType == VisitType.PMP) {
            if (previousNextDueHours != null) {
                return previousNextDueHours.add(intervalHours);
            }
            BigDecimal gridPoint = lastDoneHours.divide(intervalHours, 0, RoundingMode.CEILING)
                    .multiply(intervalHours);
            return gridPoint.add(intervalHours);
        }
        // OCM and OTHER: the next due moves with the actual completion.
        return lastDoneHours.add(intervalHours);
    }

    public static LocalDate nextDueDate(VisitType visitType, LocalDate previousNextDueDate,
                                        LocalDate lastDoneDate, Integer intervalDays) {
        if (intervalDays == null || intervalDays <= 0 || lastDoneDate == null) {
            return previousNextDueDate;
        }
        if ((visitType == VisitType.PMI || visitType == VisitType.PMP)
                && previousNextDueDate != null) {
            return previousNextDueDate.plusDays(intervalDays);
        }
        // OCM / OTHER, or a PMI/PMP with no scheduled date yet (a date
        // grid has no fixed origin, so the first completion establishes it).
        return lastDoneDate.plusDays(intervalDays);
    }
}
