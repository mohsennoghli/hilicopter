package ir.negahdar.heli.service.asset;

import ir.negahdar.heli.model.asset.Asset;
import ir.negahdar.heli.model.asset.AssetDetailDto;
import ir.negahdar.heli.model.asset.AssetDto;
import ir.negahdar.heli.model.asset.AssetRequest;
import ir.negahdar.heli.model.asset.HistoricalRecordDto;
import ir.negahdar.heli.model.asset.LogbookEntryDto;
import ir.negahdar.heli.model.asset.LogbookEntryType;
import ir.negahdar.heli.model.asset.UnitItemImportResult;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/** Unit-item (asset) operations: register, list, search, detail, logbook and history views. */
public interface AssetService {

    AssetDto create(AssetRequest request);

    /**
     * Import unit items from an .xlsx workbook (POST /api/unit-items/import).
     * First row is the header: code, name, type, serial (required),
     * registration, status, totalHours, totalCycles, nextMaintenanceDue
     * (optional). Each data row is validated the same way as {@link #create}
     * (code and serial number unique); a failed row is reported in the
     * result and never fails the whole import.
     * Transaction choice: ONE transaction per row (see the implementation),
     * so one bad row can never roll back the rows already imported.
     */
    UnitItemImportResult importFromExcel(InputStream input) throws IOException;

    List<AssetDto> listAll();

    List<AssetDto> search(String q);

    AssetDto getById(Long id);

    AssetDetailDto getDetailById(Long id);

    Asset findById(Long id);

    List<LogbookEntryDto> logbook(Long assetId);

    List<HistoricalRecordDto> history(Long assetId);

    /**
     * Add flown time to an asset's totals (EndDay, form 12-2408, CH-17):
     * total hours grow by the flown hours and total landings and total
     * cycles both grow by the landings of the day.
     */
    AssetDto addFlightTime(Long assetId, BigDecimal flightHours, int landings);

    /** Record one logbook entry for an asset (used by EndDay, CH-17). */
    LogbookEntryDto addLogbookEntry(Long assetId, LocalDate entryDate, LogbookEntryType entryType,
                                   String description, BigDecimal flightHours, Integer flightCycles);
}
