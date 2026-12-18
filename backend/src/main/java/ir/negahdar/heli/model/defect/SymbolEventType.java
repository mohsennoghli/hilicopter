package ir.negahdar.heli.model.defect;

/**
 * Kind of symbol event recorded in defect_symbol_history. DOWNGRADE,
 * UPGRADE_AUTO and DOWNGRADE_CANCELLED are defined now (Form 13 design)
 * and are first written by the Down Grade stage; stage 1 writes INITIAL,
 * ASSIGN, CARRY_FORWARD and RE_ENTER.
 */
public enum SymbolEventType {
    INITIAL,
    ASSIGN,
    CORRECTION,
    CARRY_FORWARD,
    RE_ENTER,
    DOWNGRADE,
    UPGRADE_AUTO,
    DOWNGRADE_CANCELLED
}
