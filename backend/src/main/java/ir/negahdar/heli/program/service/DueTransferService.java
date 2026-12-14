package ir.negahdar.heli.program.service;

import ir.negahdar.heli.defect.service.DefectService;
import ir.negahdar.heli.program.model.DueTransferResult;

/**
 * Due-transfer engine (Phase B: CH-06, CH-07, CH-22, CC-01, decision 2).
 * When the due of a -18 inspection or a -16 program arrives, the item is
 * entered on form -13 as a Red X defect and the source row becomes
 * TRANSFERRED. A due -16 program additionally gets a DRAFT work order
 * (automatic work-order generation, Wave 3) — one per program, never a
 * duplicate of an already-open order.
 *
 * Placement: this service lives in the program module because it reads
 * program-owned data (inspections, programs) and the due rule lives with
 * that data; it creates defects only through DefectService, so the
 * dependency direction stays one-way (program -> defect) and no cycle is
 * created — the defect module never depends on the program module.
 */
public interface DueTransferService {

    /**
     * Transfer every due -18 inspection and -16 program of one asset to
     * form -13. Idempotent: a source already TRANSFERRED is never
     * transferred again, so running twice creates nothing the second time.
     * Each due -16 program also gets one DRAFT work order (automatic
     * work-order generation, Wave 3); a program that already has an OPEN
     * work order gets none — see DueTransferResult.workOrders.
     */
    DueTransferResult runForAsset(Long assetId);
}
