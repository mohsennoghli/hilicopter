package ir.negahdar.heli.report.service;

import ir.negahdar.heli.report.model.ReportDetailDto;
import ir.negahdar.heli.report.model.ReportSummaryDto;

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

    /**
     * Same drill-down, searched on the server: {@code query} matches any
     * displayed cell (case-insensitive) across ALL records behind the
     * chart number, not only the first page shipped to the browser.
     * Blank query behaves exactly like {@link #getDetail(String, String)}.
     */
    ReportDetailDto getDetail(String chart, String label, String query);
}
