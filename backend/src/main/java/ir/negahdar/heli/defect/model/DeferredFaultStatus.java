package ir.negahdar.heli.defect.model;

/**
 * Status of a DA Form 2408-14-1 deferred fault.
 * DEFERRED: the fault is on the deferral register and must be re-entered
 * on the current -13-1 by the re-enter date. RE_ENTERED: it has been
 * re-entered (the new -13-1 fault carries the work). CORRECTED: it was
 * corrected while deferred.
 */
public enum DeferredFaultStatus {

    DEFERRED,
    RE_ENTERED,
    CORRECTED
}
