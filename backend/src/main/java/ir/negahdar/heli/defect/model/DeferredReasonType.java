package ir.negahdar.heli.defect.model;

/**
 * Why a fault was transferred to DA Form 2408-14 (CH-31). FAULT: the fault
 * itself was deferred. INSPECTION: the fault came from a due -18/-16 item
 * transferred as a Red X defect (source_type INSPECTION/PROGRAM).
 */
public enum DeferredReasonType {
    FAULT,
    INSPECTION
}
