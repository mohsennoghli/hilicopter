package ir.negahdar.heli.program.model;

/**
 * Context of a DA Form 2408-13-3 technical inspection (DA Pam 95-4).
 * TI findings are recorded here for every TI, including acceptance,
 * phase-completion and in-process/final inspections; scheduled inspections
 * and test flights at field level NEVER go on a -13-3.
 */
public enum InspectionContext {

    ACCEPTANCE,
    PHASE_COMPLETION,
    TRANSFER,
    ACCIDENT_COMBAT_NATURAL,
    DEPOT_ENTRY,
    DEPOT_COMPLETION,
    IN_PROCESS_FINAL,
    IN_SHOP_COMPONENT_REPAIR
}
