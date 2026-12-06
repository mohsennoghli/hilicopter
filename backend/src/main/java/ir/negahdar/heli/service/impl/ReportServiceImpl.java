package ir.negahdar.heli.service.impl;

import ir.negahdar.heli.common.StatusSymbol;
import ir.negahdar.heli.model.AssetStatus;
import ir.negahdar.heli.model.DefectStatus;
import ir.negahdar.heli.model.InspectionStatus;
import ir.negahdar.heli.model.ProgramStatus;
import ir.negahdar.heli.model.ReportCountDto;
import ir.negahdar.heli.model.ReportSummaryDto;
import ir.negahdar.heli.model.WorkOrderStatus;
import ir.negahdar.heli.repository.AssetRepository;
import ir.negahdar.heli.repository.DefectRepository;
import ir.negahdar.heli.repository.InspectionRepository;
import ir.negahdar.heli.repository.ProgramRepository;
import ir.negahdar.heli.repository.WorkOrderRepository;
import ir.negahdar.heli.service.ReportService;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Reports: every number is an aggregate query — no table is loaded into
 * memory to count it (800 assets, ~4,300 defects). Group-by rows come
 * back as Object[] (group value, count); null groups (unassigned symbol
 * or status) are skipped, they are not a chart slice.
 */
@Service
@Transactional(readOnly = true)
public class ReportServiceImpl implements ReportService {

    private final AssetRepository assetRepository;
    private final DefectRepository defectRepository;
    private final WorkOrderRepository workOrderRepository;
    private final InspectionRepository inspectionRepository;
    private final ProgramRepository programRepository;

    public ReportServiceImpl(AssetRepository assetRepository,
                             DefectRepository defectRepository,
                             WorkOrderRepository workOrderRepository,
                             InspectionRepository inspectionRepository,
                             ProgramRepository programRepository) {
        this.assetRepository = assetRepository;
        this.defectRepository = defectRepository;
        this.workOrderRepository = workOrderRepository;
        this.inspectionRepository = inspectionRepository;
        this.programRepository = programRepository;
    }

    @Override
    public ReportSummaryDto getSummary() {
        Map<String, Long> fleetStatus = group(assetRepository.countByStatus());
        Map<String, Long> fleetType = group(assetRepository.countByType());
        Map<String, Long> defectStatus = group(defectRepository.countByStatus());
        Map<String, Long> defectSymbol = group(defectRepository.countBySymbol());
        Map<String, Long> ataChapter = group(defectRepository.countByAtaChapter());
        Map<String, Long> workOrderStatus = group(workOrderRepository.countByStatus());

        long inspectionsDue = inspectionRepository.countByStatus(InspectionStatus.DUE);
        long inspectionsOverdue = inspectionRepository.countByStatus(InspectionStatus.OVERDUE);
        LocalDate today = LocalDate.now();
        long inspectionsDueSoon = inspectionRepository.countDueSoonActive(today, today.plusDays(2));

        return new ReportSummaryDto(
                assetRepository.count(),
                count(fleetStatus, AssetStatus.AIRWORTHY),
                count(fleetStatus, AssetStatus.GROUNDED),
                count(fleetStatus, AssetStatus.IN_MAINTENANCE),
                count(fleetStatus, AssetStatus.RETIRED),
                count(defectStatus, DefectStatus.OPEN) + count(defectStatus, DefectStatus.IN_PROGRESS),
                inspectionsDue + inspectionsOverdue,
                count(workOrderStatus, WorkOrderStatus.DRAFT)
                        + count(workOrderStatus, WorkOrderStatus.OPEN)
                        + count(workOrderStatus, WorkOrderStatus.IN_PROGRESS)
                        + count(workOrderStatus, WorkOrderStatus.AWAITING_PARTS)
                        + count(workOrderStatus, WorkOrderStatus.PENDING_APPROVAL),
                byEnum(fleetStatus, AssetStatus.values()),
                ordered(fleetType),
                byEnum(defectStatus, DefectStatus.values()),
                byEnum(defectSymbol, StatusSymbol.values()),
                topFaultSystems(ataChapter),
                byEnum(workOrderStatus, WorkOrderStatus.values()),
                inspectionsDueSoon,
                inspectionsDue,
                inspectionsOverdue,
                programRepository.countByStatus(ProgramStatus.DUE_SOON),
                programRepository.countByStatus(ProgramStatus.OVERDUE));
    }

    /** Group-by rows (already ordered by the query) as label/count pairs. */
    private List<ReportCountDto> ordered(Map<String, Long> grouped) {
        List<ReportCountDto> out = new ArrayList<>();
        grouped.forEach((label, count) -> out.add(new ReportCountDto(label, count)));
        return out;
    }

    /** Every enum value as a slice, in enum order, zero when absent. */
    private List<ReportCountDto> byEnum(Map<String, Long> grouped, Enum<?>[] values) {
        List<ReportCountDto> out = new ArrayList<>();
        for (Enum<?> value : values) {
            out.add(new ReportCountDto(value.name(), grouped.getOrDefault(value.name(), 0L)));
        }
        return out;
    }

    /** Top 10 ATA chapters by defect count, labelled "ATA 29" style. */
    private List<ReportCountDto> topFaultSystems(Map<String, Long> ataChapter) {
        List<ReportCountDto> out = new ArrayList<>();
        ataChapter.forEach((chapter, count) -> {
            if (out.size() < 10) {
                out.add(new ReportCountDto("ATA " + chapter, count));
            }
        });
        return out;
    }

    private long count(Map<String, Long> grouped, Enum<?> value) {
        return grouped.getOrDefault(value.name(), 0L);
    }

    /** Object[] group rows to an insertion-ordered label -> count map. */
    private Map<String, Long> group(List<Object[]> rows) {
        Map<String, Long> out = new LinkedHashMap<>();
        for (Object[] row : rows) {
            if (row[0] == null) {
                continue;
            }
            out.put(String.valueOf(row[0]), ((Number) row[1]).longValue());
        }
        return out;
    }
}
