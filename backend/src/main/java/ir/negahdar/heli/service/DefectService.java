package ir.negahdar.heli.service;

import ir.negahdar.heli.dto.DefectDto;
import ir.negahdar.heli.dto.DefectRequest;
import ir.negahdar.heli.dto.RecurringDefectDto;
import ir.negahdar.heli.exception.ResourceNotFoundException;
import ir.negahdar.heli.model.Defect;
import ir.negahdar.heli.model.DefectStatus;
import ir.negahdar.heli.repository.DefectRepository;
import ir.negahdar.heli.repository.PartRepository;
import ir.negahdar.heli.repository.RecurringDefectRepository;
import ir.negahdar.heli.repository.WorkOrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class DefectService {

    private final DefectRepository defectRepository;
    private final RecurringDefectRepository recurringDefectRepository;
    private final HelicopterService helicopterService;
    private final PartRepository partRepository;
    private final WorkOrderRepository workOrderRepository;

    public DefectService(DefectRepository defectRepository,
                         RecurringDefectRepository recurringDefectRepository,
                         HelicopterService helicopterService,
                         PartRepository partRepository,
                         WorkOrderRepository workOrderRepository) {
        this.defectRepository = defectRepository;
        this.recurringDefectRepository = recurringDefectRepository;
        this.helicopterService = helicopterService;
        this.partRepository = partRepository;
        this.workOrderRepository = workOrderRepository;
    }

    @Transactional(readOnly = true)
    public List<DefectDto> list(Long helicopterId, DefectStatus status) {
        List<Defect> defects;
        if (helicopterId != null && status != null) {
            defects = defectRepository.findByHelicopterIdAndStatus(helicopterId, status);
        } else if (helicopterId != null) {
            defects = defectRepository.findByHelicopterId(helicopterId);
        } else if (status != null) {
            defects = defectRepository.findByStatus(status);
        } else {
            defects = defectRepository.findAll();
        }
        return defects.stream().map(this::toDto).toList();
    }

    public DefectDto create(DefectRequest request) {
        Defect defect = new Defect();
        defect.setHelicopter(helicopterService.findById(request.helicopterId()));
        if (request.partId() != null) {
            defect.setPart(partRepository.findById(request.partId())
                    .orElseThrow(() -> new ResourceNotFoundException("Part not found: " + request.partId())));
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
            defect.setWorkOrder(workOrderRepository.findById(request.workOrderId())
                    .orElseThrow(() -> new ResourceNotFoundException("Work order not found: " + request.workOrderId())));
        }
        defect.setCreatedAt(LocalDateTime.now());
        return toDto(defectRepository.save(defect));
    }

    @Transactional(readOnly = true)
    public List<RecurringDefectDto> listRecurring() {
        return recurringDefectRepository.findByRecurringTrue().stream()
                .map(r -> new RecurringDefectDto(r.getId(), r.getDefect().getId(),
                        r.getHelicopter().getId(), r.getAtaChapter(), r.getFailureMode(),
                        r.getOccurrenceCount(), r.getFlightSegmentsWindow(), r.getRecurring(),
                        r.getStatus(), r.getCreatedDate()))
                .toList();
    }

    public DefectDto toDto(Defect d) {
        return new DefectDto(d.getId(), d.getHelicopter().getId(), d.getHelicopter().getCode(),
                d.getPart() == null ? null : d.getPart().getId(),
                d.getTitle(), d.getDescription(), d.getAtaChapter(), d.getStatusSymbol(),
                d.getStatus(), d.getReportedBy(), d.getFlightHoursAtReport(),
                d.getFlightCyclesAtReport(), d.getReportedDate(),
                d.getWorkOrder() == null ? null : d.getWorkOrder().getId());
    }
}
