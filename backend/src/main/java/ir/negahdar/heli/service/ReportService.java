package ir.negahdar.heli.service;

import ir.negahdar.heli.model.ReportDetailDto;
import ir.negahdar.heli.model.ReportSummaryDto;

/**
 * Reports: read-only aggregates for the Reports page. No tables of its
 * own — every number is computed from the existing tables at request time.
 */
public interface ReportService {

    ReportSummaryDto getSummary();

    /**
     * The records behind one clicked chart slice/bar or KPI card.
     * {@code chart} names the dataset (fleetStatus, fleetType,
     * defectStatus, defectSymbol, faultSystem, workOrderStatus, due,
     * kpi); {@code label} is the slice value inside it (for example
     * GROUNDED, Bell 214A, ATA 29, programsOverdue).
     */
    ReportDetailDto getDetail(String chart, String label);
}
