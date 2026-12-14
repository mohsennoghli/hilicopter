package ir.negahdar.heli.model.report;

import java.util.List;

/**
 * The whole Reports page in one JSON object: KPI numbers plus every chart
 * dataset. Nothing here is stored — every number is computed from the
 * existing tables (assets, defects, work_orders, inspections, programs)
 * with aggregate queries at request time.
 *
 * Definitions: ready = AIRWORTHY assets; open defects = OPEN + IN_PROGRESS;
 * due inspections = DUE + OVERDUE; open work orders = DRAFT, OPEN,
 * IN_PROGRESS, AWAITING_PARTS or PENDING_APPROVAL; due soon = an ACTIVE
 * inspection whose next due date falls within 2 days (the same "Due Soon —
 * Complete Early" rule the detail page uses).
 */
public record ReportSummaryDto(
        long totalAssets,
        long readyAssets,
        long groundedAssets,
        long inMaintenanceAssets,
        long retiredAssets,
        long openDefects,
        long dueInspections,
        long openWorkOrders,
        List<ReportCountDto> fleetByStatus,
        List<ReportCountDto> fleetByType,
        List<ReportCountDto> defectsByStatus,
        List<ReportCountDto> defectsBySymbol,
        List<ReportCountDto> topFaultSystems,
        List<ReportCountDto> workOrdersByStatus,
        long inspectionsDueSoon,
        long inspectionsDue,
        long inspectionsOverdue,
        long programsDueSoon,
        long programsOverdue,
        long partsNearLimit) {
}
