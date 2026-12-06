package ir.negahdar.heli.program.model;

/** Outcome of one due-transfer run for one asset (Phase B, CH-06/CH-22/CC-01). */
public record DueTransferResult(
        /** Red X defects created on form -13 in this run. */
        int created,
        /** Of which came from -18 inspections. */
        int inspections,
        /** Of which came from -16 programs. */
        int programs) {
}
