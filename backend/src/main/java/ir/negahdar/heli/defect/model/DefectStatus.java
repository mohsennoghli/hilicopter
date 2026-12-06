package ir.negahdar.heli.defect.model;

public enum DefectStatus {
    OPEN,
    IN_PROGRESS,
    DEFERRED,
    CARRIED_FORWARD,
    CLOSED,
    /**
     * Phase D (CH-25): the fault has been transferred to DA Form 2408-14
     * (uncorrected faults). It no longer appears on form -13 (open-defects
     * lists exclude it) and lives on the -14 register until it is
     * re-entered on the current -13-1. DEFERRED is kept for deferrals
     * recorded before V10; new transfers set IN_14.
     */
    IN_14
}
