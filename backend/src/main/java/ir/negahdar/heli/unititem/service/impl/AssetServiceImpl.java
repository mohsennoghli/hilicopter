package ir.negahdar.heli.unititem.service.impl;

import ir.negahdar.heli.common.exception.InvalidStateException;
import ir.negahdar.heli.common.exception.ResourceNotFoundException;
import ir.negahdar.heli.defect.model.DefectStatus;
import ir.negahdar.heli.defect.repository.DefectRepository;
import ir.negahdar.heli.defect.service.DefectService;
import ir.negahdar.heli.unititem.model.Assembly;
import ir.negahdar.heli.unititem.model.AssemblyDto;
import ir.negahdar.heli.unititem.model.Asset;
import ir.negahdar.heli.unititem.model.AssetDetailDto;
import ir.negahdar.heli.unititem.model.AssetDto;
import ir.negahdar.heli.unititem.model.AssetRequest;
import ir.negahdar.heli.unititem.model.AssetStatus;
import ir.negahdar.heli.unititem.model.HistoricalRecordDto;
import ir.negahdar.heli.unititem.model.LogbookEntry;
import ir.negahdar.heli.unititem.model.LogbookEntryDto;
import ir.negahdar.heli.unititem.model.LogbookEntryType;
import ir.negahdar.heli.unititem.repository.AssemblyRepository;
import ir.negahdar.heli.unititem.repository.AssetRepository;
import ir.negahdar.heli.unititem.repository.HistoricalRecordRepository;
import ir.negahdar.heli.unititem.repository.LogbookEntryRepository;
import ir.negahdar.heli.unititem.service.AssetService;
import ir.negahdar.heli.unititem.service.EngineService;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class AssetServiceImpl implements AssetService {

    private final AssetRepository assetRepository;
    private final LogbookEntryRepository logbookEntryRepository;
    private final HistoricalRecordRepository historicalRecordRepository;
    // Deliberate, read-only cross-module query: the unit-item list shows the
    // open-defect count per asset. It stays a repository read (not a
    // DefectService call) so the core unititem module never depends on the
    // defect process module — the dependency direction stays one-way
    // (processes depend on the core, never the reverse).
    private final DefectRepository defectRepository;
    private final AssemblyRepository assemblyRepository;
    // Engines are part of the unit-item core (same module), so creating an
    // asset also creates its engines (CC-02): engine 1 always, engine 2
    // for twin-engine types.
    private final EngineService engineService;

    public AssetServiceImpl(AssetRepository assetRepository,
                             LogbookEntryRepository logbookEntryRepository,
                             HistoricalRecordRepository historicalRecordRepository,
                             DefectRepository defectRepository,
                             AssemblyRepository assemblyRepository,
                             EngineService engineService) {
        this.assetRepository = assetRepository;
        this.logbookEntryRepository = logbookEntryRepository;
        this.historicalRecordRepository = historicalRecordRepository;
        this.defectRepository = defectRepository;
        this.assemblyRepository = assemblyRepository;
        this.engineService = engineService;
    }

    // Unit-item list: every asset is one unit item, identified by its unique code.
    @Override
    @Transactional
    public AssetDto create(AssetRequest request) {
        if (assetRepository.findByCode(request.code()).isPresent()) {
            throw new InvalidStateException("Asset code already exists: " + request.code());
        }
        if (assetRepository.findBySerialNumber(request.serialNumber()).isPresent()) {
            throw new InvalidStateException("Serial number already exists: " + request.serialNumber());
        }
        Asset asset = new Asset();
        asset.setCode(request.code());
        asset.setName(request.name());
        asset.setType(request.type());
        asset.setSerialNumber(request.serialNumber());
        asset.setRegistration(request.registration());
        asset.setStatus(request.status() == null ? AssetStatus.AIRWORTHY : request.status());
        asset.setTotalHours(request.totalHours() == null ? BigDecimal.ZERO : request.totalHours());
        int cycles = request.totalCycles() == null ? 0 : request.totalCycles();
        asset.setTotalCycles(cycles);
        // Landings track cycles: a new asset has made as many landings as cycles.
        asset.setTotalLandings(cycles);
        asset.setNextMaintenanceDue(request.nextMaintenanceDue());
        asset.setCreatedAt(LocalDateTime.now());
        Asset saved = assetRepository.save(asset);
        // CC-02: a new asset gets its engines at once (engine 1 always,
        // engine 2 for twin-engine types), so the detail page and the
        // inspection/flight forms can rely on the engines list.
        engineService.createEnginesForAsset(saved);
        return toDto(saved);
    }

    @Override
    public List<AssetDto> listAll() {
        return assetRepository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    public List<AssetDto> search(String q) {
        if (q == null || q.isBlank()) {
            return listAll();
        }
        String query = q.trim();
        List<Asset> found = assetRepository.findByCode(query)
                .map(List::of)
                .orElseGet(() -> assetRepository.findBySerialNumber(query)
                        .map(List::of)
                        .orElseGet(() -> assetRepository.findByTypeContainingIgnoreCase(query)));
        return found.stream().map(this::toDto).toList();
    }

    @Override
    public AssetDto getById(Long id) {
        return toDto(findById(id));
    }

    @Override
    public AssetDetailDto getDetailById(Long id) {
        Asset h = findById(id);
        return new AssetDetailDto(h.getId(), h.getCode(), h.getName(), h.getType(), h.getSerialNumber(),
                h.getRegistration(), h.getStatus(), h.getTotalHours(), h.getTotalCycles(),
                h.getTotalLandings(), h.getNextMaintenanceDue(), openDefectCount(h.getId()),
                assemblyTree(h.getId()));
    }

    // Assembly configuration tree: roots are assemblies with no parent.
    private List<AssemblyDto> assemblyTree(Long assetId) {
        List<Assembly> all = assemblyRepository.findByAssetId(assetId);
        Map<Long, List<AssemblyDto>> byParent = new HashMap<>();
        List<AssemblyDto> roots = new ArrayList<>();
        Map<Long, AssemblyDto> byId = new HashMap<>();
        for (Assembly a : all) {
            AssemblyDto dto = new AssemblyDto(a.getId(), a.getName(), a.getAssemblyType(),
                    a.getPosition(), a.getCode(), new ArrayList<>());
            byId.put(a.getId(), dto);
        }
        for (Assembly a : all) {
            AssemblyDto dto = byId.get(a.getId());
            if (a.getParentAssembly() == null) {
                roots.add(dto);
            } else {
                byParent.computeIfAbsent(a.getParentAssembly().getId(), k -> new ArrayList<>()).add(dto);
            }
        }
        for (AssemblyDto dto : byId.values()) {
            dto.children().addAll(byParent.getOrDefault(dto.id(), List.of()));
        }
        return roots;
    }

    private long openDefectCount(Long assetId) {
        return defectRepository.countByAssetIdAndStatus(assetId, DefectStatus.OPEN);
    }

    @Override
    public Asset findById(Long id) {
        return assetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Asset not found: " + id));
    }

    @Override
    @Transactional
    public AssetDto addFlightTime(Long assetId, BigDecimal flightHours, int landings) {
        Asset asset = findById(assetId);
        BigDecimal hours = flightHours == null ? BigDecimal.ZERO : flightHours;
        asset.setTotalHours(asset.getTotalHours().add(hours));
        asset.setTotalLandings(asset.getTotalLandings() + landings);
        asset.setTotalCycles(asset.getTotalCycles() + landings);
        return toDto(assetRepository.save(asset));
    }

    @Override
    @Transactional
    public LogbookEntryDto addLogbookEntry(Long assetId, LocalDate entryDate, LogbookEntryType entryType,
                                           String description, BigDecimal flightHours, Integer flightCycles) {
        Asset asset = findById(assetId);
        LogbookEntry entry = new LogbookEntry();
        entry.setAsset(asset);
        entry.setEntryDate(entryDate == null ? LocalDate.now() : entryDate);
        entry.setEntryType(entryType);
        entry.setDescription(description);
        entry.setFlightHours(flightHours);
        entry.setFlightCycles(flightCycles);
        entry.setCreatedAt(LocalDateTime.now());
        entry = logbookEntryRepository.save(entry);
        return new LogbookEntryDto(entry.getId(), entry.getEntryDate(), entry.getEntryType(),
                entry.getDescription(), entry.getFlightHours(), entry.getFlightCycles(),
                entry.getCrsReference(), entry.getCreatedBy());
    }

    @Override
    public List<LogbookEntryDto> logbook(Long assetId) {
        findById(assetId);
        return logbookEntryRepository.findByAssetIdOrderByEntryDateDesc(assetId).stream()
                .map(e -> new LogbookEntryDto(e.getId(), e.getEntryDate(), e.getEntryType(),
                        e.getDescription(), e.getFlightHours(), e.getFlightCycles(),
                        e.getCrsReference(), e.getCreatedBy()))
                .toList();
    }

    @Override
    public List<HistoricalRecordDto> history(Long assetId) {
        findById(assetId);
        return historicalRecordRepository.findByAssetIdOrderByEventDateDesc(assetId).stream()
                .map(r -> new HistoricalRecordDto(r.getId(),
                        r.getPart() == null ? null : r.getPart().getId(),
                        r.getRecordType(), r.getEventDate(), r.getDescription(),
                        r.getHoursAtEvent(), r.getCyclesAtEvent(), r.getReference()))
                .toList();
    }

    private AssetDto toDto(Asset h) {
        return new AssetDto(h.getId(), h.getCode(), h.getName(), h.getType(), h.getSerialNumber(),
                h.getRegistration(), h.getStatus(), h.getTotalHours(), h.getTotalCycles(),
                h.getTotalLandings(), h.getNextMaintenanceDue(), openDefectCount(h.getId()));
    }
}
