package ir.negahdar.heli.model;

public enum ProgramStatus {
    ACTIVE,
    DUE_SOON,
    OVERDUE,
    COMPLETED,
    SUSPENDED,
    /** Due date reached and the program moved to form -13 (Phase B transfer engine, decision 2). */
    TRANSFERRED
}
