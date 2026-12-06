package ir.negahdar.heli.defect.service;

import ir.negahdar.heli.defect.model.DefectDto;
import ir.negahdar.heli.defect.model.DefectRequest;
import ir.negahdar.heli.defect.model.Form13RecordDto;
import ir.negahdar.heli.defect.model.Form13Status;
import java.util.List;

/**
 * DA Form 2408-13 records: the container holding the defects of one
 * aircraft. A -13 is NOT closed until ALL its defects are dispositioned —
 * corrected via a work order (CLOSED), transferred to form -14 (IN_14),
 * or carried forward to the next -13 (CARRIED_FORWARD). An old -13 winds
 * down while the newest one is active, so an asset can transiently have
 * two OPEN -13 records; new defects always attach to the NEWEST open one.
 */
public interface Form13Service {

    /** Newest OPEN -13 of the asset, creating one when none is open. */
    Form13RecordDto getOrCreateOpen(Long assetId);

    /** All OPEN -13 records of the asset, newest first. */
    List<Form13RecordDto> listOpenByAsset(Long assetId);

    /**
     * All -13 records, newest first (global grid). A null status means
     * all statuses; otherwise only records of that status.
     */
    List<Form13RecordDto> listAll(Form13Status status);

    Form13RecordDto getById(Long id);

    /**
     * Manually open a -13 for an asset. 409 when the asset already has an
     * open -13 — carry-forward opens the next one internally, so a manual
     * open is only for the no-open-record case.
     */
    Form13RecordDto openNew(Long assetId, String remarks);

    /**
     * Create several defects on one -13 in one call. The -13 must be the
     * NEWEST open one (new defects always go to the newest open -13) and
     * every request must belong to that -13's asset. Each defect is
     * created exactly like a single create (same validation, Fault
     * Information Block defaults and 3-times check).
     */
    List<DefectDto> addDefects(Long form13Id, List<DefectRequest> requests);

    /**
     * Close a -13. Allowed ONLY when every defect on it is dispositioned
     * (CLOSED, IN_14 or CARRIED_FORWARD); otherwise 409 naming the
     * still-undispositioned defects. Close moves no defect. Returns the
     * closed record.
     */
    Form13RecordDto close(Long id);
}
