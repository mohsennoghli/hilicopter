package ir.negahdar.heli.controller;

import ir.negahdar.heli.model.ReportDetailDto;
import ir.negahdar.heli.model.ReportSummaryDto;
import ir.negahdar.heli.service.ReportService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Reports page: one endpoint returning every KPI and chart dataset in a
 * single JSON object. Read-only; the numbers are computed live from the
 * existing tables, so the page always reflects the current fleet.
 */
@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/summary")
    public ReportSummaryDto summary() {
        return reportService.getSummary();
    }

    /** Records behind one clicked chart slice/bar or KPI card. */
    @GetMapping("/details")
    public ReportDetailDto details(@RequestParam String chart,
                                   @RequestParam String label,
                                   @RequestParam(required = false) String q) {
        return reportService.getDetail(chart, label, q);
    }
}
