package ir.negahdar.heli.unititem.service.impl;

import ir.negahdar.heli.common.exception.ResourceNotFoundException;
import ir.negahdar.heli.unititem.model.Asset;
import ir.negahdar.heli.unititem.model.Engine;
import ir.negahdar.heli.unititem.model.EngineDto;
import ir.negahdar.heli.unititem.model.TwinEngineTypes;
import ir.negahdar.heli.unititem.repository.AssetRepository;
import ir.negahdar.heli.unititem.repository.EngineRepository;
import ir.negahdar.heli.unititem.service.EngineService;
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

    public EngineServiceImpl(EngineRepository engineRepository,
                             AssetRepository assetRepository) {
        this.engineRepository = engineRepository;
        this.assetRepository = assetRepository;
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
        if (TwinEngineTypes.isTwinEngine(asset.getType())) {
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
