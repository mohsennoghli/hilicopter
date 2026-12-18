package ir.negahdar.heli.service.defect.impl;

import ir.negahdar.heli.model.defect.StatusSymbol;
import ir.negahdar.heli.exception.common.InvalidStateException;
import ir.negahdar.heli.exception.common.ResourceNotFoundException;
import ir.negahdar.heli.model.defect.CarryForwardStatus;
import ir.negahdar.heli.model.component.Part;
import ir.negahdar.heli.service.component.ComponentService;
import ir.negahdar.heli.model.defect.CarryForwardRequest;
import ir.negahdar.heli.model.defect.CorrectRequest;
import ir.negahdar.heli.model.defect.Defect;
import ir.negahdar.heli.model.defect.DefectDetailDto;
import ir.negahdar.heli.model.defect.DefectDto;
import ir.negahdar.heli.model.defect.DefectRequest;
import ir.negahdar.heli.model.defect.DefectSourceType;
import ir.negahdar.heli.model.defect.DefectStatus;
import ir.negahdar.heli.model.defect.DefectSymbolHistory;
import ir.negahdar.heli.model.defect.DefectSymbolHistoryDto;
import ir.negahdar.heli.model.defect.SymbolEventSource;
import ir.negahdar.heli.model.defect.SymbolEventType;
import ir.negahdar.heli.model.defect.DeferRequest;
import ir.negahdar.heli.model.defect.DeferredFault;
import ir.negahdar.heli.model.defect.DeferredFaultDto;
import ir.negahdar.heli.model.defect.DeferredFaultStatus;
import ir.negahdar.heli.model.defect.DeferredReasonType;
import ir.negahdar.heli.model.defect.Form13Record;
import ir.negahdar.heli.model.defect.Form13Status;
import ir.negahdar.heli.model.defect.MostSeriousDto;
import ir.negahdar.heli.model.defect.RecurringDefect;
import ir.negahdar.heli.model.defect.RecurringDefectDto;
import ir.negahdar.heli.model.defect.RecurringDefectStatus;
import ir.negahdar.heli.model.defect.RelatedAction;
import ir.negahdar.heli.model.defect.RelatedActionDto;
import ir.negahdar.heli.model.defect.RelatedActionRequest;
import ir.negahdar.heli.model.defect.SymbolAssignmentRequest;
import ir.negahdar.heli.model.defect.TiFinding;
import ir.negahdar.heli.model.defect.TiFindingDto;
import ir.negahdar.heli.model.defect.TiFindingRequest;
import ir.negahdar.heli.repository.defect.DefectRepository;
import ir.negahdar.heli.repository.defect.DefectSymbolHistoryRepository;
import ir.negahdar.heli.repository.defect.DeferredFaultRepository;
import ir.negahdar.heli.repository.defect.Form13RecordRepository;
import ir.negahdar.heli.repository.defect.RecurringDefectRepository;
import ir.negahdar.heli.repository.defect.RelatedActionRepository;
import ir.negahdar.heli.repository.defect.TiFindingRepository;
import ir.negahdar.heli.service.defect.DefectService;
import ir.negahdar.heli.model.asset.Asset;
import ir.negahdar.heli.service.asset.AssetService;
import ir.negahdar.heli.model.workorder.WorkOrder;
import ir.negahdar.heli.model.workorder.WorkOrderDto;
import ir.negahdar.heli.model.workorder.WorkOrderStatus;
import ir.negahdar.heli.service.workorder.WorkOrderService;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ir.negahdar.heli.service.defect.Form13Service;

@Service
@Transactional
public class DefectServiceImpl implements DefectService {

    private final DefectRepository defectRepository;
    private final DefectSymbolHistoryRepository symbolHistoryRepository;
    private final RecurringDefectRepository recurringDefectRepository;
    private final RelatedActionRepository relatedActionRepository;
    private final TiFindingRepository tiFindingRepository;
    private final DeferredFaultRepository deferredFaultRepository;
    private final Form13RecordRepository form13RecordRepository;
    private final AssetService assetService;
    private final ComponentService componentService;
    private final WorkOrderService workOrderService;

    public DefectServiceImpl(DefectRepository defectRepository,
                             DefectSymbolHistoryRepository symbolHistoryRepository,
                             RecurringDefectRepository recurringDefectRepository,
                             RelatedActionRepository relatedActionRepository,
                             TiFindingRepository tiFindingRepository,
                             DeferredFaultRepository deferredFaultRepository,
                             Form13RecordRepository form13RecordRepository,
                             AssetService assetService,
                             ComponentService componentService,
                             WorkOrderService workOrderService) {
        this.defectRepository = defectRepository;
        this.symbolHistoryRepository = symbolHistoryRepository;
        this.recurringDefectRepository = recurringDefectRepository;
        this.relatedActionRepository = relatedActionRepository;
        this.tiFindingRepository = tiFindingRepository;
        this.deferredFaultRepository = deferredFaultRepository;
        this.form13RecordRepository = form13RecordRepository;
        this.assetService = assetService;
        this.componentService = componentService;
        this.workOrderService = workOrderService;
    }

    @Override
    @Transactional(readOnly = true)
    public List<DefectDto> list(Long assetId, DefectStatus status) {
        List<Defect> defects;
        if (assetId != null && status != null) {
            defects = defectRepository.findByAssetIdAndStatus(assetId, status);
        } else if (assetId != null) {
            defects = defectRepository.findByAssetId(assetId);
        } else if (status != null) {
            defects = defectRepository.findByStatus(status);
        } else {
            defects = defectRepository.findAll();
        }
        return defects.stream().map(this::toDto).toList();
    }

    @Override
    public DefectDto create(DefectRequest request) {
        Defect defect = new Defect();
        defect.setAsset(assetService.findById(request.assetId()));
        if (request.partId() != null) {
            defect.setPart(componentService.findPartById(request.partId()));
        }
        defect.setTitle(request.title());
        defect.setDescription(request.description());
        defect.setAtaChapter(request.ataChapter());
        defect.setStatusSymbol(request.statusSymbol());
        defect.setStatus(request.status());
        defect.setReportedBy(request.reportedBy());
        defect.setFlightHoursAtReport(request.flightHoursAtReport());
        defect.setFlightCyclesAtReport(request.flightCyclesAtReport());
        defect.setReportedDate(request.reportedDate() == null ? LocalDate.now() : request.reportedDate());
        if (request.workOrderId() != null) {
            defect.setWorkOrder(workOrderService.findById(request.workOrderId()));
        }
        // DA Form 2408-13-1, Fault Information Block, Part I.
        defect.setWhenDiscovered(request.whenDiscovered());
        defect.setHowRecognized(request.howRecognized());
        defect.setMalfunctionEffect(request.malfunctionEffect());
        defect.setSystemCode(request.systemCode());
        defect.setWuc(request.wuc());
        defect.setFunctionalGroupCode(request.functionalGroupCode());
        defect.setDelayReason(request.delayReason());
        defect.setTimeDiscovered(request.timeDiscovered());
        defect.setCorrosionFlag(request.corrosionFlag());
        defect.setSourceType(request.sourceType());
        defect.setSourceId(request.sourceId());
        defect.setGrounding(request.grounding() != null && request.grounding());
        // Form -13: the new defect attaches to the NEWEST open -13 of the
        // asset (auto-created when none is open). Due-transfer defects
        // come through this same path, so they land on the -13 too.
        defect.setForm13(openForm13For(defect.getAsset()));
        defect.setCreatedAt(LocalDateTime.now());
        Defect saved = defectRepository.save(defect);
        // Form 13 stage 1: the create-time symbol is the first history
        // event. A due-transfer defect (source set) is marked as coming
        // from the due engine, never as a technical-inspector assignment.
        boolean fromDueEngine = saved.getSourceType() != null;
        recordSymbolHistory(saved, SymbolEventType.INITIAL, null, saved.getStatusSymbol(),
                saved.getReportedBy(), fromDueEngine ? "SYSTEM" : "REPORTER",
                fromDueEngine ? SymbolEventSource.DUE_ENGINE : SymbolEventSource.MANUAL_REPORT,
                null, null);
        // Repetition counting is reporting-only: the same-title automatic
        // transfer to -14 is disabled (Form 13 stage 1) because repetition
        // is defined by tracing the same defect's registration/transfer
        // chain, not by same-title occurrences. Manual transfer to -14
        // and its symbol rules are unchanged.
        checkRecurring(saved);
        return toDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public DefectDetailDto getById(Long id) {
        Defect defect = findDefect(id);
        return new DefectDetailDto(toDto(defect), listRelatedActions(id),
                listTiFindings(id), listDeferrals(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<RecurringDefectDto> listRecurring() {
        return recurringDefectRepository.findByRecurringTrue().stream()
                .map(r -> new RecurringDefectDto(r.getId(), r.getDefect().getId(),
                        r.getAsset().getId(), r.getAtaChapter(), r.getFailureMode(),
                        r.getOccurrenceCount(), r.getFlightSegmentsWindow(), r.getRecurring(),
                        r.getStatus(), r.getCreatedDate()))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public long countOpenByAssetId(Long assetId) {
        return defectRepository.countByAssetIdAndStatus(assetId, DefectStatus.OPEN);
    }

    @Override
    @Transactional(readOnly = true)
    public MostSeriousDto mostSeriousOpen(Long assetId) {
        String assetCode = assetService.findById(assetId).getCode();
        // Deferred faults still count: deferral does not clear the symbol
        // (DA Pam 95-4). Carried-forward and closed faults do not. IN_14
        // faults count too — they are deferred faults, only filed on -14.
        List<Defect> open = defectRepository.findByAssetId(assetId).stream()
                .filter(d -> d.getStatus() == DefectStatus.OPEN
                        || d.getStatus() == DefectStatus.IN_PROGRESS
                        || d.getStatus() == DefectStatus.DEFERRED
                        || d.getStatus() == DefectStatus.IN_14)
                .toList();
        Defect worst = open.stream()
                .max(Comparator.comparingInt(d -> severity(d.getStatusSymbol())))
                .orElse(null);
        if (worst == null) {
            return new MostSeriousDto(assetId, assetCode, null, null, null);
        }
        return new MostSeriousDto(assetId, assetCode, worst.getStatusSymbol(),
                worst.getId(), worst.getTitle());
    }

    /** Severity order on DA Form 2408-13 block 10: X > circled X > dash > diagonal. */
    private int severity(StatusSymbol symbol) {
        if (symbol == null) {
            return 0;
        }
        return switch (symbol) {
            case X -> 4;
            case CIRCLED_X -> 3;
            case DASH -> 2;
            case DIAGONAL -> 1;
        };
    }

    @Override
    @Transactional(readOnly = true)
    public List<RelatedActionDto> listRelatedActions(Long defectId) {
        findDefect(defectId);
        return relatedActionRepository.findByDefectIdOrderByLineNoAsc(defectId).stream()
                .map(this::toRelatedActionDto).toList();
    }

    @Override
    public RelatedActionDto addRelatedAction(Long defectId, RelatedActionRequest request) {
        Defect defect = findDefect(defectId);
        RelatedAction action = new RelatedAction();
        action.setDefect(defect);
        Integer lineNo = request.lineNo();
        if (lineNo == null) {
            lineNo = relatedActionRepository.findByDefectIdOrderByLineNoAsc(defectId).stream()
                    .mapToInt(RelatedAction::getLineNo).max().orElse(0) + 1;
        }
        action.setLineNo(lineNo);
        action.setStaSymbol(request.staSymbol());
        action.setRelatedActionText(request.relatedActionText());
        action.setActionText(request.actionText());
        action.setPerformerPid(request.performerPid());
        action.setCategory(request.category());
        action.setMmh(request.mmh());
        action.setStaInitialled(request.staInitialled() != null && request.staInitialled());
        action.setSatisfactory(request.satisfactory());
        action.setCreatedAt(LocalDateTime.now());
        return toRelatedActionDto(relatedActionRepository.save(action));
    }

    @Override
    @Transactional(readOnly = true)
    public List<TiFindingDto> listTiFindings(Long defectId) {
        findDefect(defectId);
        return tiFindingRepository.findByDefectId(defectId).stream()
                .map(this::toTiFindingDto).toList();
    }

    @Override
    public TiFindingDto addTiFinding(Long defectId, TiFindingRequest request) {
        Defect defect = findDefect(defectId);
        TiFinding finding = new TiFinding();
        finding.setDefect(defect);
        finding.setOrganization(request.organization());
        finding.setTypeInspection(request.typeInspection());
        finding.setInspectionContext(request.inspectionContext());
        finding.setFindings(request.findings());
        finding.setTiPid(request.tiPid());
        finding.setTiManHours(request.tiManHours());
        finding.setInspOk(request.inspOk());
        finding.setCreatedAt(LocalDateTime.now());
        return toTiFindingDto(tiFindingRepository.save(finding));
    }

    @Override
    @Transactional(readOnly = true)
    public List<DeferredFaultDto> listDeferrals(Long defectId) {
        findDefect(defectId);
        return deferredFaultRepository.findByDefectId(defectId).stream()
                .map(this::toDeferredFaultDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<DeferredFaultDto> listDeferredFaultsByAsset(Long assetId) {
        assetService.findById(assetId);
        return deferredFaultRepository.findByDefectAssetId(assetId).stream()
                .map(this::toDeferredFaultDto).toList();
    }

    @Override
    public DefectDto correctDefect(Long id, CorrectRequest request) {
        Defect defect = findDefect(id);
        if (defect.getStatus() != DefectStatus.OPEN && defect.getStatus() != DefectStatus.IN_PROGRESS) {
            throw new InvalidStateException("Only an OPEN or IN_PROGRESS fault can be corrected: " + id);
        }
        StatusSymbol symbol = defect.getStatusSymbol();
        if (symbol == StatusSymbol.X || symbol == StatusSymbol.CIRCLED_X) {
            // A corrected X / circled X fault needs independent TI inspection:
            // "Insp OK" + signature + TIPID; the inspector must not have done
            // the work being inspected (DA Pam 95-4 para 1-9).
            if (request.tiPid() == null || request.tiPid().isBlank()) {
                throw new InvalidStateException("An X / circled X fault needs an independent TI sign-off (tiPid).");
            }
            if (request.tiPid().equals(request.correctedBy())) {
                throw new InvalidStateException("The TI inspector must not be the person who did the work.");
            }
            if (request.inspOk() == null || !request.inspOk()) {
                throw new InvalidStateException("An X / circled X fault needs an 'Insp OK' TI sign-off.");
            }
        }
        defect.setActionCode(request.actionCode());
        defect.setActionText(request.actionText());
        defect.setCorrectedBy(request.correctedBy());
        defect.setCorrectingCategory(request.category());
        defect.setCorrectingManHours(request.manHours());
        defect.setCorrectedDate(request.correctedDate());
        defect.setTiPid(request.tiPid());
        defect.setTiManHours(request.tiManHours());
        defect.setInspOk(request.inspOk());
        defect.setStatus(DefectStatus.CLOSED);
        return toDto(defectRepository.save(defect));
    }

    @Override
    public DeferredFaultDto deferDefect(Long id, DeferRequest request) {
        Defect defect = findDefect(id);
        if (defect.getStatus() != DefectStatus.OPEN && defect.getStatus() != DefectStatus.IN_PROGRESS) {
            throw new InvalidStateException("Only an OPEN or IN_PROGRESS fault can be deferred: " + id);
        }
        // A grounding X or circled X fault shall NEVER be deferred
        // (DA Form 2408-14-1 rule, DA Pam 95-4).
        if (defect.getStatusSymbol() == StatusSymbol.X || defect.getStatusSymbol() == StatusSymbol.CIRCLED_X) {
            throw new InvalidStateException("A grounding X or circled X fault shall never be deferred (DA Form 2408-14-1).");
        }
        // Phase D (CH-26): a grounding fault (any symbol) shall never move to -14.
        if (Boolean.TRUE.equals(defect.getGrounding())) {
            throw new InvalidStateException("A grounding fault shall never be deferred to Form -14.");
        }
        // Phase E (CH-30): only a Red - (DASH) or Red / (DIAGONAL) fault
        // may be transferred to -14.
        if (defect.getStatusSymbol() != StatusSymbol.DASH && defect.getStatusSymbol() != StatusSymbol.DIAGONAL) {
            throw new InvalidStateException("Only a Red - (DASH) or Red / (DIAGONAL) fault can be transferred to Form -14.");
        }
        return toDeferredFaultDto(transferToFourteen(defect, request.reasonForDelay(),
                request.authorisedBy(), request.reEnterByDate(),
                request.transferredBy(), request.reasonType()));
    }

    @Override
    public DefectDto assignSymbol(Long id, SymbolAssignmentRequest request) {
        Defect defect = findDefect(id);
        if (defect.getStatus() == DefectStatus.CLOSED || defect.getStatus() == DefectStatus.CARRIED_FORWARD) {
            throw new InvalidStateException("Symbol cannot be assigned to a CLOSED or CARRIED_FORWARD fault: " + id);
        }
        applySymbolChange(defect, request.symbol(), SymbolEventType.ASSIGN,
                request.tiPid(), "TECHNICAL_INSPECTOR",
                SymbolEventSource.TECHNICAL_INSPECTOR, null, null);
        defect.setSymbolAssignedBy(request.tiPid());
        defect.setSymbolAssignedDate(request.date() == null ? LocalDate.now() : request.date());
        return toDto(defectRepository.save(defect));
    }

    @Override
    @Transactional(readOnly = true)
    public List<DefectSymbolHistoryDto> listSymbolHistory(Long defectId) {
        findDefect(defectId);
        return symbolHistoryRepository.findByDefectIdOrderByCreatedAtAscIdAsc(defectId)
                .stream().map(DefectSymbolHistoryDto::from).toList();
    }

    /**
     * The single point through which a defect's status symbol changes
     * (Form 13 stage 1): sets the symbol and writes the history row in
     * the same transaction. No other code path may overwrite the symbol.
     * Actor name/role are recorded as given; there is no authentication
     * or access control yet, and no authority is derived from them.
     */
    private void applySymbolChange(Defect defect, StatusSymbol newSymbol,
                                   SymbolEventType eventType, String actorName,
                                   String actorRole, SymbolEventSource source,
                                   String reason, Long sourceDefectId) {
        StatusSymbol previous = defect.getStatusSymbol();
        defect.setStatusSymbol(newSymbol);
        recordSymbolHistory(defect, eventType, previous, newSymbol,
                actorName, actorRole, source, reason, sourceDefectId);
    }

    private void recordSymbolHistory(Defect defect, SymbolEventType eventType,
                                     StatusSymbol fromSymbol, StatusSymbol toSymbol,
                                     String actorName, String actorRole,
                                     SymbolEventSource source, String reason,
                                     Long sourceDefectId) {
        DefectSymbolHistory history = new DefectSymbolHistory();
        history.setDefect(defect);
        history.setEventType(eventType);
        history.setFromSymbol(fromSymbol);
        history.setToSymbol(toSymbol);
        history.setActorName(actorName);
        history.setActorRole(actorRole);
        // actorUserId stays null until authentication exists.
        history.setSource(source);
        history.setReason(reason);
        history.setSourceDefectId(sourceDefectId);
        history.setCreatedAt(LocalDateTime.now());
        symbolHistoryRepository.save(history);
    }

    @Override
    public WorkOrderDto createWorkOrderForDefect(Long id) {
        Defect defect = findDefect(id);
        if (defect.getWorkOrder() != null) {
            throw new InvalidStateException("Fault already has a work order: "
                    + defect.getWorkOrder().getWoNumber());
        }
        if (defect.getStatus() == DefectStatus.CLOSED
                || defect.getStatus() == DefectStatus.CARRIED_FORWARD
                || defect.getStatus() == DefectStatus.IN_14) {
            throw new InvalidStateException("Only an OPEN, IN_PROGRESS or DEFERRED fault can be converted to a work order: " + id);
        }
        // A fault transferred from a due -16 program already has its work
        // covered: the due-transfer run generated a DRAFT work order
        // linked to that program. Converting the fault reuses that order
        // instead of creating a second one for the same program work.
        if (defect.getSourceType() == DefectSourceType.PROGRAM && defect.getSourceId() != null) {
            Optional<WorkOrderDto> existing = workOrderService.findOpenForProgram(defect.getSourceId());
            if (existing.isPresent()) {
                defect.setWorkOrder(workOrderService.findById(existing.get().id()));
                if (defect.getStatus() == DefectStatus.OPEN) {
                    defect.setStatus(DefectStatus.IN_PROGRESS);
                }
                defectRepository.save(defect);
                return existing.get();
            }
        }
        WorkOrderDto created = workOrderService.createForDefect(defect);
        defect.setWorkOrder(workOrderService.findById(created.id()));
        if (defect.getStatus() == DefectStatus.OPEN) {
            defect.setStatus(DefectStatus.IN_PROGRESS);
        }
        defectRepository.save(defect);
        return created;
    }

    /**
     * The single transfer path to DA Form 2408-14-1, used by the manual
     * defer (gate and row button, CH-30) and by the automatic 3-times
     * transfer (CH-28). Creates the -14-1 record with the three dates
     * (CH-29) and the reason type (CH-31) and moves the fault to IN_14
     * (CH-25), off form -13. Callers enforce the transfer rules first.
     */
    private DeferredFault transferToFourteen(Defect defect, String reasonForDelay,
                                             String authorisedBy, LocalDate reEnterByDate,
                                             String transferredBy, DeferredReasonType reasonType) {
        DeferredFault deferred = new DeferredFault();
        deferred.setDefect(defect);
        deferred.setReasonForDelay(reasonForDelay);
        deferred.setAuthorisedBy(authorisedBy);
        deferred.setAuthorisationDate(LocalDate.now());
        deferred.setReEnterByDate(reEnterByDate);
        // CH-29: observed = the defect's discovery date. whenDiscovered is a
        // code and timeDiscovered a time, not dates, so the recorded
        // discovery date is reportedDate; the creation date is the fallback.
        deferred.setObservedDate(defect.getReportedDate() == null
                ? defect.getCreatedAt().toLocalDate() : defect.getReportedDate());
        deferred.setTransferredDate(LocalDate.now());
        deferred.setTransferredBy(transferredBy);
        deferred.setReasonType(reasonType == null ? reasonTypeFor(defect) : reasonType);
        deferred.setStatus(DeferredFaultStatus.DEFERRED);
        deferred.setCreatedAt(LocalDateTime.now());
        deferred = deferredFaultRepository.save(deferred);
        defect.setStatus(DefectStatus.IN_14);
        defectRepository.save(defect);
        return deferred;
    }

    /** CH-31: a fault transferred by the due-transfer engine is an INSPECTION reason, the rest are FAULT. */
    private DeferredReasonType reasonTypeFor(Defect defect) {
        return defect.getSourceType() == DefectSourceType.INSPECTION
                || defect.getSourceType() == DefectSourceType.PROGRAM
                ? DeferredReasonType.INSPECTION : DeferredReasonType.FAULT;
    }

    /**
     * Same-title repetition counting, REPORTING ONLY (Form 13 stage 1).
     * The count (same asset + same title + same ATA chapter, including
     * the fault just created) still maintains the recurring-defect row
     * and its flag at 3 occurrences, but it no longer transfers anything
     * to form -14 automatically: repetition for the -14 rule is defined
     * by tracing the same defect's registration/transfer chain, which is
     * a later stage. Manual transfer to -14 is unchanged.
     */
    private void checkRecurring(Defect defect) {
        long occurrences = defectRepository.countByAssetIdAndTitleAndAtaChapter(
                defect.getAsset().getId(), defect.getTitle(), defect.getAtaChapter());
        RecurringDefect row = recurringDefectRepository
                .findByAssetIdAndAtaChapterAndFailureMode(defect.getAsset().getId(),
                        defect.getAtaChapter(), defect.getTitle())
                .orElseGet(() -> {
                    RecurringDefect created = new RecurringDefect();
                    created.setDefect(defect);
                    created.setAsset(defect.getAsset());
                    created.setAtaChapter(defect.getAtaChapter());
                    created.setFailureMode(defect.getTitle());
                    created.setFlightSegmentsWindow(15);
                    created.setStatus(RecurringDefectStatus.OPEN);
                    created.setCreatedDate(LocalDate.now());
                    return created;
                });
        row.setDefect(defect);
        row.setOccurrenceCount((int) occurrences);
        row.setRecurring(occurrences >= 3);
        recurringDefectRepository.save(row);
    }

    @Override
    public DefectDto carryForwardDefect(Long id, CarryForwardRequest request) {
        Defect defect = findDefect(id);
        if (defect.getStatus() != DefectStatus.OPEN
                && defect.getStatus() != DefectStatus.IN_PROGRESS
                && defect.getStatus() != DefectStatus.DEFERRED) {
            throw new InvalidStateException("Only an OPEN, IN_PROGRESS or DEFERRED fault can be carried forward: " + id);
        }
        // Explicit "CF" closeout: record the carry-forward, then re-enter the
        // whole Fault Information Block as a new -13-1 fault. The new fault
        // keeps the exact same title/name (one name — no rename); only its
        // -13 changes: it goes to the NEXT -13, never the one it came from,
        // so the old -13 can wind down while the newest one is active.
        LocalDate carriedFrom = request != null && request.carriedFromDate() != null
                ? request.carriedFromDate() : LocalDate.now();
        String reason = request != null ? request.reason() : null;
        componentService.recordCarryForward(defect, reason, carriedFrom, CarryForwardStatus.OPEN);
        Defect next = copyForReEntry(defect);
        next.setForm13(nextForm13ForCarryForward(defect));
        Defect savedNext = defectRepository.save(next);
        // The carried fault keeps the exact same symbol; the transfer
        // itself is recorded on its timeline, pointing at the origin.
        recordSymbolHistory(savedNext, SymbolEventType.CARRY_FORWARD,
                defect.getStatusSymbol(), savedNext.getStatusSymbol(),
                null, null, SymbolEventSource.CARRY_FORWARD, reason, defect.getId());
        defect.setStatus(DefectStatus.CARRIED_FORWARD);
        defect.setCarriedForwardTo(savedNext);
        defectRepository.save(defect);
        return toDto(savedNext);
    }

    @Override
    public DefectDto reEnterDeferredFault(Long deferredFaultId) {
        DeferredFault deferred = deferredFaultRepository.findById(deferredFaultId)
                .orElseThrow(() -> new ResourceNotFoundException("Deferred fault not found: " + deferredFaultId));
        if (deferred.getStatus() != DeferredFaultStatus.DEFERRED) {
            throw new InvalidStateException("Only a DEFERRED fault can be re-entered: " + deferredFaultId);
        }
        Defect original = deferred.getDefect();
        Defect next = copyForReEntry(original);
        String note = "Re-entered from DA Form 2408-14-1 deferral #" + deferred.getId();
        next.setDescription(original.getDescription() == null || original.getDescription().isBlank()
                ? note : note + ": " + original.getDescription());
        // The re-entered fault is live work again: it goes to the NEWEST
        // open -13 of the asset (auto-created when none is open).
        next.setForm13(openForm13For(next.getAsset()));
        next = defectRepository.save(next);
        recordSymbolHistory(next, SymbolEventType.RE_ENTER,
                original.getStatusSymbol(), next.getStatusSymbol(),
                null, null, SymbolEventSource.RE_ENTRY_FROM_14, note, original.getId());
        deferred.setStatus(DeferredFaultStatus.RE_ENTERED);
        deferred.setReEnteredFault(next);
        // CH-29: the fault returns to -13 today.
        deferred.setReturnDate(LocalDate.now());
        deferredFaultRepository.save(deferred);
        // The original fault stays IN_14: its -14-1 record is history,
        // the new -13-1 fault is the live one.
        return toDto(next);
    }

    /**
     * Copy a fault for re-entry (carry-forward or -14-1 re-entry): all of the
     * Fault Information Block, Part I, travels to the new block; Part II
     * (correcting information) does not — the new fault is open work.
     *
     * Corrected carry-forward rule (Form 13, 2026-12-18): carry-forward is
     * based on the fault being unresolved, never on its symbol. A grounding
     * Red X fault carries forward exactly like any other unresolved fault,
     * keeping its symbol, description, grounding/limitation state and its
     * open work order; the transfer neither corrects the fault nor makes
     * the aircraft free to fly, and the symbol is never auto-downgraded.
     */
    private Defect copyForReEntry(Defect source) {
        Defect next = new Defect();
        next.setAsset(source.getAsset());
        next.setPart(source.getPart());
        next.setTitle(source.getTitle());
        next.setDescription(source.getDescription());
        next.setAtaChapter(source.getAtaChapter());
        next.setStatusSymbol(source.getStatusSymbol());
        // An open work order travels with the fault and the fault stays
        // IN_PROGRESS; a completed/verified/cancelled order is history
        // and is not re-linked, so a fresh order can be issued later.
        WorkOrder workOrder = source.getWorkOrder();
        boolean openWorkOrder = workOrder != null
                && workOrder.getStatus() != WorkOrderStatus.COMPLETED
                && workOrder.getStatus() != WorkOrderStatus.VERIFIED
                && workOrder.getStatus() != WorkOrderStatus.CANCELLED;
        next.setWorkOrder(openWorkOrder ? workOrder : null);
        next.setStatus(openWorkOrder ? DefectStatus.IN_PROGRESS : DefectStatus.OPEN);
        next.setReportedBy(source.getReportedBy());
        next.setFlightHoursAtReport(source.getFlightHoursAtReport());
        next.setFlightCyclesAtReport(source.getFlightCyclesAtReport());
        next.setReportedDate(LocalDate.now());
        next.setWhenDiscovered(source.getWhenDiscovered());
        next.setHowRecognized(source.getHowRecognized());
        next.setMalfunctionEffect(source.getMalfunctionEffect());
        next.setSystemCode(source.getSystemCode());
        next.setWuc(source.getWuc());
        next.setFunctionalGroupCode(source.getFunctionalGroupCode());
        next.setDelayReason(source.getDelayReason());
        next.setTimeDiscovered(source.getTimeDiscovered());
        next.setCorrosionFlag(source.getCorrosionFlag());
        next.setGrounding(source.getGrounding());
        // Symbol provenance and transfer source travel too, so the carried
        // fault does not lose who assigned its symbol or where it came from.
        next.setSymbolAssignedBy(source.getSymbolAssignedBy());
        next.setSymbolAssignedDate(source.getSymbolAssignedDate());
        next.setSourceType(source.getSourceType());
        next.setSourceId(source.getSourceId());
        next.setCreatedAt(LocalDateTime.now());
        return next;
    }

    /**
     * The -13 a new defect attaches to: the NEWEST open -13 of the asset,
     * auto-created when none is open. New defects (manual entry, single
     * report, due-transfer, -14-1 re-entry) always land here.
     * Note: this uses the Form13RecordRepository directly instead of
     * Form13Service — Form13ServiceImpl.addDefects calls back into this
     * DefectService, so depending on Form13Service here would be a
     * constructor cycle.
     */
    private Form13Record openForm13For(Asset asset) {
        if (asset == null) {
            return null;
        }
        return form13RecordRepository
                .findFirstByAssetIdAndStatusOrderByIdDesc(asset.getId(), Form13Status.OPEN)
                .orElseGet(() -> {
                    Form13Record created = new Form13Record();
                    created.setAsset(asset);
                    created.setStatus(Form13Status.OPEN);
                    created.setOpenedDate(LocalDate.now());
                    created.setCreatedAt(LocalDateTime.now());
                    return form13RecordRepository.save(created);
                });
    }

    /**
     * The -13 a carried-forward defect re-enters on. It must be a
     * DIFFERENT, newer -13 than the one the defect came from: when the
     * newest open -13 is the defect's own -13, the next -13 is opened
     * first (on demand); when a newer one already exists — a previous
     * carry-forward opened it — the defect joins that one. The old -13
     * stays OPEN until its remaining defects are dispositioned.
     */
    private Form13Record nextForm13ForCarryForward(Defect defect) {
        if (defect.getAsset() == null) {
            return null;
        }
        Form13Record current = defect.getForm13();
        Form13Record newest = form13RecordRepository
                .findFirstByAssetIdAndStatusOrderByIdDesc(defect.getAsset().getId(), Form13Status.OPEN)
                .orElse(null);
        if (newest != null && (current == null || !newest.getId().equals(current.getId()))) {
            return newest;
        }
        Form13Record next = new Form13Record();
        next.setAsset(defect.getAsset());
        next.setStatus(Form13Status.OPEN);
        next.setOpenedDate(LocalDate.now());
        next.setRemarks("Opened by carrying forward defect #" + defect.getId()
                + (current == null ? "" : " from Form 13 #" + current.getId()));
        next.setCreatedAt(LocalDateTime.now());
        return form13RecordRepository.save(next);
    }

    private Defect findDefect(Long id) {
        return defectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Defect not found: " + id));
    }

    private DefectDto toDto(Defect d) {
        return DefectDto.from(d);
    }

    private RelatedActionDto toRelatedActionDto(RelatedAction a) {
        return new RelatedActionDto(a.getId(), a.getDefect().getId(), a.getLineNo(),
                a.getStaSymbol(), a.getRelatedActionText(), a.getActionText(),
                a.getPerformerPid(), a.getCategory(), a.getMmh(),
                a.isStaInitialled(), a.getSatisfactory(), a.getCreatedAt());
    }

    private TiFindingDto toTiFindingDto(TiFinding f) {
        return new TiFindingDto(f.getId(), f.getDefect().getId(), f.getOrganization(),
                f.getTypeInspection(), f.getInspectionContext(), f.getFindings(),
                f.getTiPid(), f.getTiManHours(), f.getInspOk(), f.getCreatedAt());
    }

    private DeferredFaultDto toDeferredFaultDto(DeferredFault d) {
        return new DeferredFaultDto(d.getId(), d.getDefect().getId(),
                d.getDefect().getTitle(), d.getReasonForDelay(), d.getAuthorisedBy(),
                d.getAuthorisationDate(), d.getReEnterByDate(),
                d.getReEnteredFault() == null ? null : d.getReEnteredFault().getId(),
                d.getStatus(), d.getCreatedAt(),
                d.getObservedDate(), d.getTransferredDate(), d.getReturnDate(),
                d.getTransferredBy(), d.getReasonType());
    }
}
