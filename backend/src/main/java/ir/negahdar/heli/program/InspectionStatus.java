package ir.negahdar.heli.program;

public enum InspectionStatus {
    ACTIVE,
    DUE,
    OVERDUE,
    COMPLETED,
    CANCELLED,
    /** Due date reached and the item moved to form -13 (Phase B transfer engine). */
    TRANSFERRED
}
