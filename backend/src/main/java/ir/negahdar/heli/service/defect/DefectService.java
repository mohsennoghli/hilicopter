package ir.negahdar.heli.service.defect;

import ir.negahdar.heli.model.defect.CarryForward;
import ir.negahdar.heli.model.component.Part;
import ir.negahdar.heli.model.defect.CarryForwardRequest;
import ir.negahdar.heli.model.defect.CorrectRequest;
import ir.negahdar.heli.model.defect.Defect;
import ir.negahdar.heli.model.defect.DefectDetailDto;
import ir.negahdar.heli.model.defect.DefectDto;
import ir.negahdar.heli.model.defect.DefectRequest;
import ir.negahdar.heli.model.defect.DefectStatus;
import ir.negahdar.heli.model.defect.DefectSymbolHistoryDto;
import ir.negahdar.heli.model.defect.DeferRequest;
import ir.negahdar.heli.model.defect.DeferredFaultDto;
import ir.negahdar.heli.model.defect.MostSeriousDto;
import ir.negahdar.heli.model.defect.RecurringDefectDto;
import ir.negahdar.heli.model.defect.RelatedActionDto;
import ir.negahdar.heli.model.defect.RelatedActionRequest;
import ir.negahdar.heli.model.defect.SymbolAssignmentRequest;
import ir.negahdar.heli.model.defect.TiFindingDto;
import ir.negahdar.heli.model.defect.TiFindingRequest;
import ir.negahdar.heli.model.workorder.WorkOrderDto;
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

    /** All -14-1 deferral records of one aircraft (print sheet CH-40). */
    List<DeferredFaultDto> listDeferredFaultsByAsset(Long assetId);

    /**
     * Correct a fault (fill the -13-1 Correcting Information, Part II).
     * A grounding X / circled X fault needs an independent TI sign-off:
     * tiPid must be given, must differ from the person who did the work,
     * and inspOk must be true.
     */
    DefectDto correctDefect(Long id, CorrectRequest request);

    /**
     * Defer a fault to DA Form 2408-14-1 (CH-25/CH-26/CH-29/CH-30/CH-31).
     * A grounding X / circled X fault shall NEVER be deferred, and a
     * grounding fault (any symbol) shall never be deferred either. Only a
     * Red - (DASH) or Red / (DIAGONAL) fault may be transferred. The fault
     * becomes IN_14 and leaves form -13; the -14-1 record carries the three
     * dates (observed / transferred / return on re-enter), the transferring
     * user and the reason type (FAULT or INSPECTION, derived from the
     * fault's source when the request does not say).
     */
    DeferredFaultDto deferDefect(Long id, DeferRequest request);

    /**
     * Phase D (CH-23): TI symbol assignment — a separate step from reporting
     * the fault. Assigns/changes the status symbol and records the TI id
     * and date on the fault. Does not change the create-time symbol rule
     * or the X / circled X defer/correct rules.
     */
    DefectDto assignSymbol(Long id, SymbolAssignmentRequest request);

    /** Symbol-change timeline of one defect, oldest event first (Form 13 stage 1). */
    List<DefectSymbolHistoryDto> listSymbolHistory(Long defectId);

    /**
     * Phase D (CH-24): convert a fault into a work order. The order is
     * created DRAFT with a server-generated WO-XXXX number, linked to the
     * fault (defects.work_order_id), and the fault becomes IN_PROGRESS.
     * A fault that already has a work order, or is CLOSED, CARRIED_FORWARD
     * or IN_14, cannot be converted.
     */
    WorkOrderDto createWorkOrderForDefect(Long id);

    /**
     * Carry a fault forward: the old fault is closed with an explicit "CF"
     * marker (a CarryForward row is recorded) and a new -13-1 fault is
     * opened carrying all of the old fault's data. Returns the new fault.
     */
    DefectDto carryForwardDefect(Long id, CarryForwardRequest request);

    /**
     * Re-enter a deferred fault on the current -13-1 by its re-enter date.
     * The original fault stays IN_14 (its -14-1 record is history, now
     * stamped with the return date); the new fault is the live one.
     */
    DefectDto reEnterDeferredFault(Long deferredFaultId);
}
