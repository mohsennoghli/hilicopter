package ir.negahdar.heli.service.report.impl;

import ir.negahdar.heli.model.defect.StatusSymbol;
import ir.negahdar.heli.model.asset.AssetStatus;
import ir.negahdar.heli.model.defect.DefectStatus;
import ir.negahdar.heli.model.program.InspectionStatus;
import ir.negahdar.heli.model.program.ProgramStatus;
import ir.negahdar.heli.model.asset.Asset;
import ir.negahdar.heli.model.defect.Defect;
import ir.negahdar.heli.model.program.Inspection;
import ir.negahdar.heli.model.program.Program;
import ir.negahdar.heli.model.report.ReportCountDto;
import ir.negahdar.heli.model.report.ReportDetailDto;
import ir.negahdar.heli.model.workorder.WorkOrder;
import ir.negahdar.heli.model.report.ReportSummaryDto;
import ir.negahdar.heli.model.workorder.WorkOrderStatus;
import ir.negahdar.heli.repository.asset.AssetRepository;
import ir.negahdar.heli.repository.defect.DefectRepository;
import ir.negahdar.heli.repository.program.InspectionRepository;
import ir.negahdar.heli.model.component.Part;
import ir.negahdar.heli.repository.component.PartRepository;
import ir.negahdar.heli.repository.program.ProgramRepository;
import ir.negahdar.heli.repository.workorder.WorkOrderRepository;
import ir.negahdar.heli.service.report.ReportService;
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
    private final PartRepository partRepository;

    public ReportServiceImpl(AssetRepository assetRepository,
                             DefectRepository defectRepository,
                             WorkOrderRepository workOrderRepository,
                             InspectionRepository inspectionRepository,
                             ProgramRepository programRepository,
                             PartRepository partRepository) {
        this.assetRepository = assetRepository;
        this.defectRepository = defectRepository;
        this.workOrderRepository = workOrderRepository;
        this.inspectionRepository = inspectionRepository;
        this.programRepository = programRepository;
        this.partRepository = partRepository;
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
                programRepository.countByStatus(ProgramStatus.OVERDUE),
                partsNearLimit().size());
    }

// ------------------------------------------------------ drill-down

    /** Rows shipped to the browser per drill-down; total stays exact. */
    private static final int DETAIL_ROW_CAP = 500;

    @Override
    public ReportDetailDto getDetail(String chart, String label) {
        return getDetail(chart, label, null);
    }

    @Override
    public ReportDetailDto getDetail(String chart, String label, String query) {
        ReportDetailDto detail = buildDetail(chart, label);
        return searched(detail, query);
    }

    private ReportDetailDto buildDetail(String chart, String label) {
        switch (chart == null ? "" : chart) {
            case "fleetStatus":
                return assetDetail("Fleet by Status — " + label,
                        assetRepository.findByStatus(AssetStatus.valueOf(label)));
            case "fleetType":
                return assetDetail("Fleet by Type — " + label,
                        assetRepository.findByType(label));
            case "defectStatus":
                return defectDetail("Defects by Status — " + label,
                        defectRepository.findByStatus(DefectStatus.valueOf(label)));
            case "defectSymbol":
                return defectDetail("Defects by Status Symbol — " + label,
                        defectRepository.findByStatusSymbol(StatusSymbol.valueOf(label)));
            case "faultSystem":
                return defectDetail("Top Fault Systems — " + label,
                        defectRepository.findByAtaChapter(label.replace("ATA ", "").trim()));
            case "workOrderStatus":
                return workOrderDetail("Work Orders by Status — " + label,
                        workOrderRepository.findByStatus(WorkOrderStatus.valueOf(label)));
            case "due":
                return dueDetail(label);
            case "kpi":
                return kpiDetail(label);
            default:
                throw new IllegalArgumentException("Unknown chart: " + chart);
        }
    }

    private ReportDetailDto dueDetail(String label) {
        LocalDate today = LocalDate.now();
        switch (label) {
            case "inspectionsDueSoon":
                return inspectionDetail("Inspections due soon (within 2 days)",
                        inspectionRepository.findDueSoonActive(today, today.plusDays(2)));
            case "inspectionsDue":
                return inspectionDetail("Inspections due",
                        inspectionRepository.findByStatus(InspectionStatus.DUE));
            case "inspectionsOverdue":
                return inspectionDetail("Inspections overdue",
                        inspectionRepository.findByStatus(InspectionStatus.OVERDUE));
            case "programsDueSoon":
                return programDetail("Programs due soon",
                        programRepository.findByStatus(ProgramStatus.DUE_SOON));
            case "programsOverdue":
                return programDetail("Programs overdue",
                        programRepository.findByStatus(ProgramStatus.OVERDUE));
            default:
                throw new IllegalArgumentException("Unknown due list: " + label);
        }
    }

    private ReportDetailDto kpiDetail(String label) {
        switch (label) {
            case "totalAssets":
                return assetDetail("All aircraft", assetRepository.findAll());
            case "partsNearLimit":
                return partDetail("Parts near life limit", partsNearLimit());
            case "ready":
                return assetDetail("Ready aircraft",
                        assetRepository.findByStatus(AssetStatus.AIRWORTHY));
            case "grounded":
                return assetDetail("Grounded aircraft",
                        assetRepository.findByStatus(AssetStatus.GROUNDED));
            case "inMaintenance":
                return assetDetail("Aircraft in maintenance",
                        assetRepository.findByStatus(AssetStatus.IN_MAINTENANCE));
            case "openDefects":
                return defectDetail("Open defects", defectRepository.findByStatusIn(
                        List.of(DefectStatus.OPEN, DefectStatus.IN_PROGRESS)));
            case "dueInspections": {
                List<Inspection> due = new ArrayList<>(
                        inspectionRepository.findByStatus(InspectionStatus.DUE));
                due.addAll(inspectionRepository.findByStatus(InspectionStatus.OVERDUE));
                return inspectionDetail("Due inspections", due);
            }
            case "openWorkOrders":
                return workOrderDetail("Open work orders", workOrderRepository.findByStatusIn(
                        List.of(WorkOrderStatus.DRAFT, WorkOrderStatus.OPEN,
                                WorkOrderStatus.IN_PROGRESS, WorkOrderStatus.AWAITING_PARTS,
                                WorkOrderStatus.PENDING_APPROVAL)));
            default:
                throw new IllegalArgumentException("Unknown KPI: " + label);
        }
    }

    private ReportDetailDto assetDetail(String title, List<Asset> assets) {
        List<ReportDetailDto.Row> rows = new ArrayList<>();
        for (Asset a : assets) {
            rows.add(new ReportDetailDto.Row(
                    List.of(str(a.getCode()), str(a.getType()), str(a.getSerialNumber()),
                            str(a.getStatus()), groundingCause(a), str(a.getTotalHours()),
                            str(a.getNextMaintenanceDue())),
                    "/unit-items/" + a.getId()));
        }
        return new ReportDetailDto(title, assets.size(),
                List.of("Code", "Type", "Serial", "Status", "Cause", "Total Hours",
                        "Next Maintenance Due"), rows);
    }

    /** Why this aircraft is grounded: open grounding faults first. */
    private String groundingCause(Asset a) {
        List<Defect> open = defectRepository.findByAssetId(a.getId()).stream()
                .filter(d -> d.getStatus() == DefectStatus.OPEN
                        || d.getStatus() == DefectStatus.IN_PROGRESS)
                .toList();
        List<Defect> grounding = open.stream()
                .filter(d -> Boolean.TRUE.equals(d.getGrounding())).toList();
        List<Defect> cause = grounding.isEmpty() ? open : grounding;
        if (cause.isEmpty()) { return "—"; }
        String titles = cause.stream().limit(3)
                .map(d -> str(d.getTitle()) + " (ATA " + str(d.getAtaChapter()) + ")")
                .reduce((x, y) -> x + "؛ " + y).orElse("—");
        return cause.size() > 3 ? titles + " +" + (cause.size() - 3) : titles;
    }

    private ReportDetailDto defectDetail(String title, List<Defect> defects) {
        List<ReportDetailDto.Row> rows = new ArrayList<>();
        for (Defect d : defects) {
            rows.add(new ReportDetailDto.Row(
                    List.of(assetCode(d.getAsset()), str(d.getTitle()),
                            "ATA " + str(d.getAtaChapter()), str(d.getStatusSymbol()),
                            str(d.getStatus()), str(d.getReportedDate())),
                    d.getAsset() == null ? null : "/unit-items/" + d.getAsset().getId()));
        }
        return new ReportDetailDto(title, defects.size(),
                List.of("Aircraft", "Title", "ATA", "Symbol", "Status", "Reported Date"),
                rows);
    }

    private ReportDetailDto workOrderDetail(String title, List<WorkOrder> workOrders) {
        List<ReportDetailDto.Row> rows = new ArrayList<>();
        for (WorkOrder w : workOrders) {
            rows.add(new ReportDetailDto.Row(
                    List.of(str(w.getWoNumber()), assetCode(w.getAsset()), str(w.getType()),
                            str(w.getPriority()), str(w.getStatus()), str(w.getOpenedDate())),
                    "/work-orders/" + w.getId()));
        }
        return new ReportDetailDto(title, workOrders.size(),
                List.of("Work Order", "Aircraft", "Type", "Priority", "Status",
                        "Opened Date"), rows);
    }

    private ReportDetailDto inspectionDetail(String title, List<Inspection> inspections) {
        List<ReportDetailDto.Row> rows = new ArrayList<>();
        for (Inspection i : inspections) {
            rows.add(new ReportDetailDto.Row(
                    List.of(assetCode(i.getAsset()), str(i.getTitle()), str(i.getStatus()),
                            str(i.getLastDoneDate()), str(i.getNextDueDate()),
                            str(i.getNextDueHours())),
                    i.getAsset() == null ? null : "/unit-items/" + i.getAsset().getId()));
        }
        return new ReportDetailDto(title, inspections.size(),
                List.of("Aircraft", "Title", "Status", "Last Done", "Next Due Date",
                        "Next Due (Hours)"), rows);
    }

    private ReportDetailDto programDetail(String title, List<Program> programs) {
        List<ReportDetailDto.Row> rows = new ArrayList<>();
        for (Program p : programs) {
            rows.add(new ReportDetailDto.Row(
                    List.of(assetCode(p.getAsset()), str(p.getTitle()), str(p.getStatus()),
                            str(p.getLastDoneDate()), str(p.getNextDueDate()),
                            str(p.getNextDueHours())),
                    p.getAsset() == null ? null : "/unit-items/" + p.getAsset().getId()));
        }
        return new ReportDetailDto(title, programs.size(),
                List.of("Aircraft", "Title", "Status", "Last Done", "Next Due Date",
                        "Next Due (Hours)"), rows);
    }

    /** Life-limited parts within 10% of their limit or 30 days of it. */
    private List<Part> partsNearLimit() {
        LocalDate limit = LocalDate.now().plusDays(30);
        List<Part> out = new ArrayList<>();
        for (Part p : partRepository.findByLifeLimited(true)) {
            boolean near = false;
            if (p.getLifeLimitHours() != null && p.getTsnHours() != null
                    && p.getLifeLimitHours().signum() > 0
                    && p.getLifeLimitHours().subtract(p.getTsnHours())
                            .divide(p.getLifeLimitHours(), 4, java.math.RoundingMode.HALF_UP)
                            .doubleValue() <= 0.10) {
                near = true;
            }
            if (p.getLifeLimitCycles() != null && p.getCsnCycles() != null
                    && p.getLifeLimitCycles() > 0
                    && (double) (p.getLifeLimitCycles() - p.getCsnCycles())
                            / p.getLifeLimitCycles() <= 0.10) {
                near = true;
            }
            if (p.getLifeLimitDate() != null && !p.getLifeLimitDate().isAfter(limit)) {
                near = true;
            }
            if (near) {
                out.add(p);
            }
        }
        return out;
    }

    private ReportDetailDto partDetail(String title, List<Part> parts) {
        List<ReportDetailDto.Row> rows = new ArrayList<>();
        for (Part p : parts) {
            Asset asset = p.getAssembly() == null ? null : p.getAssembly().getAsset();
            rows.add(new ReportDetailDto.Row(
                    List.of(assetCode(asset), str(p.getPartNumber()), str(p.getSerialNumber()),
                            str(p.getNomenclature()), str(p.getStatus()),
                            str(p.getTsnHours()) + " / " + str(p.getLifeLimitHours()),
                            str(p.getLifeLimitDate())),
                    asset == null ? null : "/unit-items/" + asset.getId()));
        }
        return new ReportDetailDto(title, parts.size(),
                List.of("Aircraft", "Part Number", "Serial", "Nomenclature", "Status",
                        "TSN / Life Limit (Hours)", "Life Limit Date"), rows);
    }

    /**
     * Search across every record behind the chart number, then ship at
     * most DETAIL_ROW_CAP rows. Without this, the in-form search only saw
     * the first 500 rows and a record past that point looked missing
     * (for example 614 ready aircraft, 2,401 closed defects).
     * Total is the exact filtered count.
     */
    private ReportDetailDto searched(ReportDetailDto detail, String query) {
        String q = query == null ? "" : query.trim().toLowerCase();
        List<ReportDetailDto.Row> matched = new ArrayList<>();
        for (ReportDetailDto.Row row : detail.rows()) {
            if (q.isEmpty() || row.cells().stream()
                    .anyMatch(c -> c != null && c.toLowerCase().contains(q))) {
                matched.add(row);
            }
        }
        List<ReportDetailDto.Row> page = matched.size() > DETAIL_ROW_CAP
                ? matched.subList(0, DETAIL_ROW_CAP) : matched;
        return new ReportDetailDto(detail.title(), matched.size(),
                detail.columns(), new ArrayList<>(page));
    }

    private String assetCode(Asset asset) {
        return asset == null ? "—" : str(asset.getCode());
    }

    private String str(Object value) {
        return value == null ? "—" : String.valueOf(value);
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
