package ir.negahdar.heli.defect;

import ir.negahdar.heli.common.StatusSymbol;
import ir.negahdar.heli.common.exception.InvalidStateException;
import ir.negahdar.heli.common.exception.ResourceNotFoundException;
import ir.negahdar.heli.component.CarryForwardStatus;
import ir.negahdar.heli.component.ComponentService;
import ir.negahdar.heli.unititem.AssetService;
import ir.negahdar.heli.workorder.WorkOrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Service
@Transactional
public class DefectServiceImpl implements DefectService {

    private final DefectRepository defectRepository;
    private final RecurringDefectRepository recurringDefectRepository;
    private final RelatedActionRepository relatedActionRepository;
    private final TiFindingRepository tiFindingRepository;
    private final DeferredFaultRepository deferredFaultRepository;
    private final AssetService assetService;
    private final ComponentService componentService;
    private final WorkOrderService workOrderService;

    public DefectServiceImpl(DefectRepository defectRepository,
                             RecurringDefectRepository recurringDefectRepository,
                             RelatedActionRepository relatedActionRepository,
                             TiFindingRepository tiFindingRepository,
                             DeferredFaultRepository deferredFaultRepository,
                             AssetService assetService,
                             ComponentService componentService,
                             WorkOrderService workOrderService) {
        this.defectRepository = defectRepository;
        this.recurringDefectRepository = recurringDefectRepository;
        this.relatedActionRepository = relatedActionRepository;
        this.tiFindingRepository = tiFindingRepository;
        this.deferredFaultRepository = deferredFaultRepository;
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
        defect.setCreatedAt(LocalDateTime.now());
        return toDto(defectRepository.save(defect));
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
        // (DA Pam 95-4). Carried-forward and closed faults do not.
        List<Defect> open = defectRepository.findByAssetId(assetId).stream()
                .filter(d -> d.getStatus() == DefectStatus.OPEN
                        || d.getStatus() == DefectStatus.IN_PROGRESS
                        || d.getStatus() == DefectStatus.DEFERRED)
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
        DeferredFault deferred = new DeferredFault();
        deferred.setDefect(defect);
        deferred.setReasonForDelay(request.reasonForDelay());
        deferred.setAuthorisedBy(request.authorisedBy());
        deferred.setAuthorisationDate(LocalDate.now());
        deferred.setReEnterByDate(request.reEnterByDate());
        deferred.setStatus(DeferredFaultStatus.DEFERRED);
        deferred.setCreatedAt(LocalDateTime.now());
        deferred = deferredFaultRepository.save(deferred);
        defect.setStatus(DefectStatus.DEFERRED);
        defectRepository.save(defect);
        return toDeferredFaultDto(deferred);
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
        // whole Fault Information Block as a new -13-1 fault.
        LocalDate carriedFrom = request != null && request.carriedFromDate() != null
                ? request.carriedFromDate() : LocalDate.now();
        String reason = request != null ? request.reason() : null;
        componentService.recordCarryForward(defect, reason, carriedFrom, CarryForwardStatus.OPEN);
        Defect next = copyForReEntry(defect);
        defect.setStatus(DefectStatus.CARRIED_FORWARD);
        defectRepository.save(defect);
        return toDto(defectRepository.save(next));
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
        next = defectRepository.save(next);
        deferred.setStatus(DeferredFaultStatus.RE_ENTERED);
        deferred.setReEnteredFault(next);
        deferredFaultRepository.save(deferred);
        // The original fault stays DEFERRED: its -14-1 record is history,
        // the new -13-1 fault is the live one.
        return toDto(next);
    }

    /**
     * Copy a fault for re-entry (carry-forward or -14-1 re-entry): all of the
     * Fault Information Block, Part I, travels to the new block; Part II
     * (correcting information) does not — the new fault is open work.
     */
    private Defect copyForReEntry(Defect source) {
        Defect next = new Defect();
        next.setAsset(source.getAsset());
        next.setPart(source.getPart());
        next.setTitle(source.getTitle());
        next.setDescription(source.getDescription());
        next.setAtaChapter(source.getAtaChapter());
        next.setStatusSymbol(source.getStatusSymbol());
        next.setStatus(DefectStatus.OPEN);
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
        next.setCreatedAt(LocalDateTime.now());
        return next;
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
                d.getStatus(), d.getCreatedAt());
    }
}
