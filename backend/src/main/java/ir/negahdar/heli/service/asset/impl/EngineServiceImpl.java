package ir.negahdar.heli.service.asset.impl;

import ir.negahdar.heli.exception.common.ResourceNotFoundException;
import ir.negahdar.heli.model.asset.Asset;
import ir.negahdar.heli.model.asset.Engine;
import ir.negahdar.heli.model.asset.EngineDto;
import ir.negahdar.heli.repository.asset.AssetRepository;
import ir.negahdar.heli.repository.asset.EngineRepository;
import ir.negahdar.heli.service.asset.EngineService;
import ir.negahdar.heli.service.reference.AircraftTypeService;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class EngineServiceImpl implements EngineService {

    private final EngineRepository engineRepository;
    private final AssetRepository assetRepository;
    // Twin-engine comes from the engine count of the type in the
    // central registry (built-in fleet list only as fallback).
    private final AircraftTypeService aircraftTypeService;

    public EngineServiceImpl(EngineRepository engineRepository,
                             AssetRepository assetRepository,
                             AircraftTypeService aircraftTypeService) {
        this.engineRepository = engineRepository;
        this.assetRepository = assetRepository;
        this.aircraftTypeService = aircraftTypeService;
    }

    @Override
    public List<EngineDto> listByAsset(Long assetId) {
        assetRepository.findById(assetId)
                .orElseThrow(() -> new ResourceNotFoundException("Asset not found: " + assetId));
        return engineRepository.findByAssetIdOrderByEngineNumberAsc(assetId).stream()
                .map(this::toDto).toList();
    }

    @Override
    @Transactional
    public void createEnginesForAsset(Asset asset) {
        createEngine(asset, 1);
        if (aircraftTypeService.isTwinEngineType(asset.getType())) {
            createEngine(asset, 2);
        }
    }

    private void createEngine(Asset asset, int engineNumber) {
        Engine engine = new Engine();
        engine.setAsset(asset);
        engine.setEngineNumber(engineNumber);
        engine.setSerialNumber(asset.getSerialNumber() + "-E" + engineNumber);
        engine.setTotalHours(asset.getTotalHours() == null ? BigDecimal.ZERO : asset.getTotalHours());
        engine.setTotalCycles(asset.getTotalCycles() == null ? 0 : asset.getTotalCycles());
        engine.setCreatedAt(LocalDateTime.now());
        engineRepository.save(engine);
    }

    @Override
    @Transactional
    public void addFlightTime(Long assetId, BigDecimal flightHours) {
        BigDecimal hours = flightHours == null ? BigDecimal.ZERO : flightHours;
        for (Engine engine : engineRepository.findByAssetIdOrderByEngineNumberAsc(assetId)) {
            engine.setTotalHours(engine.getTotalHours().add(hours));
            engineRepository.save(engine);
        }
    }

    private EngineDto toDto(Engine e) {
        return new EngineDto(e.getId(), e.getAsset().getId(), e.getEngineNumber(),
                e.getSerialNumber(), e.getTotalHours(), e.getTotalCycles());
    }
}
