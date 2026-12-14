package ir.negahdar.heli.defect.model;

/**
 * Status of a DA Form 2408-13 record. A -13 stays OPEN until every defect
 * on it is dispositioned (corrected via work order, transferred to -14,
 * or carried forward to the next -13); only then can it be closed.
 * An old -13 winds down while the newest one is active, so an asset can
 * transiently have two OPEN -13 records.
 */
public enum Form13Status {
    OPEN,
    CLOSED
}
