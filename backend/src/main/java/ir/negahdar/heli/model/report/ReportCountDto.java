package ir.negahdar.heli.model.report;

/**
 * One slice of a report chart: a label and how many rows fall under it.
 * Labels are English enum names or asset types (the program UI is
 * English); counts come from aggregate queries, never from loaded rows.
 */
public record ReportCountDto(String label, long count) {
}
