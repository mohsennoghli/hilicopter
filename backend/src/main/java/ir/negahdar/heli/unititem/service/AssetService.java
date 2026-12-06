package ir.negahdar.heli.unititem.service;

import ir.negahdar.heli.unititem.model.Asset;
import ir.negahdar.heli.unititem.model.AssetDetailDto;
import ir.negahdar.heli.unititem.model.AssetDto;
import ir.negahdar.heli.unititem.model.AssetRequest;
import ir.negahdar.heli.unititem.model.HistoricalRecordDto;
import ir.negahdar.heli.unititem.model.LogbookEntryDto;
import ir.negahdar.heli.unititem.model.LogbookEntryType;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/** Unit-item (asset) operations: register, list, search, detail, logbook and history views. */
public interface AssetService {

    AssetDto create(AssetRequest request);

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
