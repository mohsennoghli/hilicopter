package ir.negahdar.heli.defect;

import java.util.List;

/**
 * Defect operations: report (-13), list, recurring-defect (-14) reporting,
 * and the fix-or-defer gate — every open fault ends in exactly one of
 * corrected (with independent TI sign-off when X / circled X), deferred
 * (DA Form 2408-14-1, commander-authorised), or carried forward (explicit
 * "CF" closeout, re-entered as a new -13-1 fault).
 */
public interface DefectService {

    List<DefectDto> list(Long assetId, DefectStatus status);

    DefectDto create(DefectRequest request);

    /** Full -13 detail: the fault, its -13-2 actions, -13-3 TI findings and -14-1 deferrals. */
    DefectDetailDto getById(Long id);

    List<RecurringDefectDto> listRecurring();

    /** Number of OPEN defects for one asset (used by the unit-item list view). */
    long countOpenByAssetId(Long assetId);

    /** DA Form 2408-13 System Status: the most serious open symbol for one asset. */
    MostSeriousDto mostSeriousOpen(Long assetId);

    List<RelatedActionDto> listRelatedActions(Long defectId);

    RelatedActionDto addRelatedAction(Long defectId, RelatedActionRequest request);

    List<TiFindingDto> listTiFindings(Long defectId);

    TiFindingDto addTiFinding(Long defectId, TiFindingRequest request);

    List<DeferredFaultDto> listDeferrals(Long defectId);

    /**
     * Correct a fault (fill the -13-1 Correcting Information, Part II).
     * A grounding X / circled X fault needs an independent TI sign-off:
     * tiPid must be given, must differ from the person who did the work,
     * and inspOk must be true.
     */
    DefectDto correctDefect(Long id, CorrectRequest request);

    /**
     * Defer a fault to DA Form 2408-14-1. A grounding X / circled X fault
     * shall NEVER be deferred.
     */
    DeferredFaultDto deferDefect(Long id, DeferRequest request);

    /**
     * Carry a fault forward: the old fault is closed with an explicit "CF"
     * marker (a CarryForward row is recorded) and a new -13-1 fault is
     * opened carrying all of the old fault's data. Returns the new fault.
     */
    DefectDto carryForwardDefect(Long id, CarryForwardRequest request);

    /**
     * Re-enter a deferred fault on the current -13-1 by its re-enter date.
     * The original fault stays DEFERRED (its -14-1 record is history); the
     * new fault is the live one.
     */
    DefectDto reEnterDeferredFault(Long deferredFaultId);
}
