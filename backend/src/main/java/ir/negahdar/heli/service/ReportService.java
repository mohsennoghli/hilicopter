package ir.negahdar.heli.service;

import ir.negahdar.heli.model.ReportSummaryDto;

/**
 * Reports: read-only aggregates for the Reports page. No tables of its
 * own — every number is computed from the existing tables at request time.
 */
public interface ReportService {

    ReportSummaryDto getSummary();
}
