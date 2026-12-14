package ir.negahdar.heli.program.model;

/**
 * Visit type of a form -18 inspection / -16 program (CH-11, decision 4):
 * PMI (phase maintenance inspection, a fraction of the PMP), PMP (phase
 * maintenance package), OCM (on-condition maintenance — the only thing
 * that moves the PMI/PMP schedule), OTHER (everything else).
 */
public enum VisitType {
    PMI,
    PMP,
    OCM,
    OTHER
}
