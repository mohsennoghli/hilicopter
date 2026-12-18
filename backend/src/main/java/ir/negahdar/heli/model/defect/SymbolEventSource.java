package ir.negahdar.heli.model.defect;

/**
 * Where a symbol event came from, so a symbol set by the technical
 * inspector is always distinguishable from one set by the reporter, the
 * due-transfer engine, a carry-forward / -14 re-entry copy, or the V28
 * data migration that seeded synthetic history for existing defects.
 */
public enum SymbolEventSource {
    MANUAL_REPORT,
    TECHNICAL_INSPECTOR,
    DUE_ENGINE,
    CARRY_FORWARD,
    RE_ENTRY_FROM_14,
    DATA_MIGRATION
}
