package ir.negahdar.heli.unititem.service;

import ir.negahdar.heli.unititem.model.Asset;
import ir.negahdar.heli.unititem.model.Engine;
import ir.negahdar.heli.unititem.model.EngineDto;
import java.math.BigDecimal;
import java.util.List;

/**
 * Engine operations (CC-02). Engines live with the unit-item core: they
 * are part of the aircraft itself, not a process module — the flight
 * module and the program module only read them through this service.
 */
public interface EngineService {

    List<EngineDto> listByAsset(Long assetId);

    /**
     * Create the engines of a newly registered asset: engine 1 always,
     * engine 2 only for twin-engine types. Serials derive from the asset
     * serial ('-E1' / '-E2'); hours and cycles start at the asset totals.
     */
    void createEnginesForAsset(Asset asset);

    /**
     * Add flown hours to every engine of the asset (EndDay, CH-17/CH-15):
     * the same flown hours (tenths value) as the asset update. The flight
     * record's recorded engine1/2_hours are stored-as-reported and are
     * NOT used here.
     */
    void addFlightTime(Long assetId, BigDecimal flightHours);
}
