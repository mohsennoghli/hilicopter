package ir.negahdar.heli.defect.model;

/**
 * Where a defect came from. Manual reports have no source; defects created
 * by the due-transfer engine (Phase B, CH-06/CH-22) point at the inspection
 * (-18) or program (-16) they were transferred from, so a transferred
 * defect can always be traced back to its source row.
 */
public enum DefectSourceType {
    INSPECTION,
    PROGRAM
}
