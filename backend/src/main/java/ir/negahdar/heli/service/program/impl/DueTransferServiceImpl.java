package ir.negahdar.heli.service.program.impl;

import ir.negahdar.heli.model.defect.StatusSymbol;
import ir.negahdar.heli.model.defect.DefectRequest;
import ir.negahdar.heli.model.defect.DefectSourceType;
import ir.negahdar.heli.model.defect.DefectStatus;
import ir.negahdar.heli.service.defect.DefectService;
import ir.negahdar.heli.model.program.DueTransferResult;
import ir.negahdar.heli.model.program.Inspection;
import ir.negahdar.heli.model.program.InspectionStatus;
import ir.negahdar.heli.model.program.Program;
import ir.negahdar.heli.model.program.ProgramStatus;
import ir.negahdar.heli.repository.program.InspectionRepository;
import ir.negahdar.heli.repository.program.ProgramRepository;
import ir.negahdar.heli.service.program.DueTransferService;
import ir.negahdar.heli.service.workorder.WorkOrderService;
import ir.negahdar.heli.model.asset.Asset;
import ir.negahdar.heli.service.asset.AssetService;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class DueTransferServiceImpl implements DueTransferService {

    private final InspectionRepository inspectionRepository;
    private final ProgramRepository programRepository;
    private final AssetService assetService;
    private final DefectService defectService;
    private final WorkOrderService workOrderService;

    public DueTransferServiceImpl(InspectionRepository inspectionRepository,
                                  ProgramRepository programRepository,
                                  AssetService assetService,
                                  DefectService defectService,
                                  WorkOrderService workOrderService) {
        this.inspectionRepository = inspectionRepository;
        this.programRepository = programRepository;
        this.assetService = assetService;
        this.defectService = defectService;
        this.workOrderService = workOrderService;
    }

    @Override
    @Transactional
    public DueTransferResult runForAsset(Long assetId) {
        Asset asset = assetService.findById(assetId);
        LocalDate today = LocalDate.now();
        int inspections = 0;
        int programs = 0;
        int workOrders = 0;

        for (Inspection inspection : inspectionRepository.findByAssetId(assetId)) {
            if (!isTransferableInspection(inspection)) {
                continue;
            }
            if (!isDue(inspection.getNextDueDate(), inspection.getNextDueHours(), asset.getTotalHours())) {
                continue;
            }
            String title = "Due inspection: " + inspection.getTitle();
            String description = "Transferred to Form -13 by the due-transfer engine. "
                    + "Source: Form -18 inspection #" + inspection.getId()
                    + (inspection.getDescription() == null || inspection.getDescription().isBlank()
                    ? "" : " — " + inspection.getDescription())
                    + dueText(inspection.getNextDueDate(), inspection.getNextDueHours());
            // Inspections carry no ATA chapter of their own; "00" is the
            // general-airframe chapter, so the -13 fault stays valid.
            defectService.create(transferRequest(asset, title, description, "00",
                    DefectSourceType.INSPECTION, inspection.getId(), today));
            inspection.setStatus(InspectionStatus.TRANSFERRED);
            inspectionRepository.save(inspection);
            inspections++;
        }

        for (Program program : programRepository.findByAssetId(assetId)) {
            if (!isTransferableProgram(program)) {
                continue;
            }
            if (!isDue(program.getNextDueDate(), program.getNextDueHours(), asset.getTotalHours())) {
                continue;
            }
            String title = "Due program: " + program.getTitle();
            String description = "Transferred to Form -13 by the due-transfer engine. "
                    + "Source: Form -16 program #" + program.getId()
                    + dueText(program.getNextDueDate(), program.getNextDueHours());
            String ataChapter = program.getActivityCard() == null
                    || program.getActivityCard().getAtaChapter() == null
                    ? "00" : program.getActivityCard().getAtaChapter();
            defectService.create(transferRequest(asset, title, description, ataChapter,
                    DefectSourceType.PROGRAM, program.getId(), today));
            program.setStatus(ProgramStatus.TRANSFERRED);
            programRepository.save(program);
            programs++;
            // Automatic work-order generation (Wave 3): the same due
            // program also gets a DRAFT work order. createForProgram is
            // get-or-create, so a re-run (or the manual button) never
            // duplicates — only a newly created order is counted.
            if (workOrderService.findOpenForProgram(program.getId()).isEmpty()) {
                workOrderService.createForProgram(program);
                workOrders++;
            }
        }

        return new DueTransferResult(inspections + programs, inspections, programs, workOrders);
    }

    /**
     * Only live inspections can transfer. TRANSFERRED sources are skipped —
     * this is what makes the run idempotent. COMPLETED and CANCELLED
     * inspections are finished work, not due work.
     */
    private boolean isTransferableInspection(Inspection inspection) {
        return inspection.getStatus() == InspectionStatus.ACTIVE
                || inspection.getStatus() == InspectionStatus.DUE
                || inspection.getStatus() == InspectionStatus.OVERDUE;
    }

    /**
     * Only live programs can transfer (decision 2: -16 is a transfer
     * source). SUSPENDED and COMPLETED programs are not due work, and
     * TRANSFERRED ones have already been moved to form -13.
     */
    private boolean isTransferableProgram(Program program) {
        return program.getStatus() == ProgramStatus.ACTIVE
                || program.getStatus() == ProgramStatus.DUE_SOON
                || program.getStatus() == ProgramStatus.OVERDUE;
    }

    /**
     * Due has arrived when the due date is today or past, or when the
     * asset has flown up to (or past) the due hours. CH-07: overdue items
     * are included by this same rule — an OVERDUE status, or a past due
     * date, is simply a due that has already arrived, not a separate path.
     * A source with neither a due date nor due hours can never be due.
     */
    private boolean isDue(LocalDate nextDueDate, BigDecimal nextDueHours, BigDecimal totalHours) {
        if (nextDueDate != null && !nextDueDate.isAfter(LocalDate.now())) {
            return true;
        }
        return nextDueHours != null && totalHours != null
                && nextDueHours.compareTo(totalHours) <= 0;
    }

    private String dueText(LocalDate nextDueDate, BigDecimal nextDueHours) {
        StringBuilder text = new StringBuilder();
        if (nextDueDate != null) {
            text.append(" Due date: ").append(nextDueDate).append(".");
        }
        if (nextDueHours != null) {
            text.append(" Due hours: ").append(nextDueHours).append(".");
        }
        return text.toString();
    }

    /**
     * One Red X defect on form -13 for one due source, built through the
     * normal defect-creation path so validation and the Fault Information
     * Block defaults stay consistent. The defect is OPEN, reported by the
     * transfer engine, and carries the source reference for traceability.
     */
    private DefectRequest transferRequest(Asset asset, String title, String description,
                                          String ataChapter, DefectSourceType sourceType,
                                          Long sourceId, LocalDate today) {
        return new DefectRequest(
                asset.getId(), null, title, description, ataChapter,
                StatusSymbol.X, DefectStatus.OPEN, "Due Transfer",
                asset.getTotalHours(), asset.getTotalCycles(), today, null,
                null, null, null, null, null, null, null, null, null,
                sourceType, sourceId, true); // Red X grounds the aircraft
    }
}
