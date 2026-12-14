package ir.negahdar.heli.model.report;

import java.util.List;

/**
 * Drill-down behind one chart slice/bar (or KPI card) on the Reports
 * page: the records that make up the clicked number, as a simple table.
 * {@code total} is the full record count; {@code rows} is capped so a
 * big slice never ships thousands of rows to the browser. Each row
 * carries the in-app link of its record (aircraft or work order).
 */
public record ReportDetailDto(
        String title,
        long total,
        List<String> columns,
        List<Row> rows) {

    public record Row(List<String> cells, String link) {
    }
}
