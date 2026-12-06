package ir.negahdar.heli.component;

import ir.negahdar.heli.common.exception.InvalidStateException;
import ir.negahdar.heli.common.exception.ResourceNotFoundException;
import ir.negahdar.heli.defect.Defect;
import ir.negahdar.heli.unititem.Assembly;
import ir.negahdar.heli.unititem.AssemblyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional(readOnly = true)
public class ComponentServiceImpl implements ComponentService {

    private final PartRepository partRepository;
    private final CannibalizationRepository cannibalizationRepository;
    private final CarryForwardRepository carryForwardRepository;
    private final AssemblyRepository assemblyRepository;

    public ComponentServiceImpl(PartRepository partRepository,
                                CannibalizationRepository cannibalizationRepository,
                                CarryForwardRepository carryForwardRepository,
                                AssemblyRepository assemblyRepository) {
        this.partRepository = partRepository;
        this.cannibalizationRepository = cannibalizationRepository;
        this.carryForwardRepository = carryForwardRepository;
        this.assemblyRepository = assemblyRepository;
    }

    @Override
    public Part findPartById(Long id) {
        return partRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Part not found: " + id));
    }

    @Override
    @Transactional
    public PartDto createPart(PartRequest request) {
        if (partRepository.findBySerialNumber(request.serialNumber()).isPresent()) {
            throw new InvalidStateException("Serial number already exists: " + request.serialNumber());
        }
        Assembly assembly = assemblyRepository.findById(request.assemblyId())
                .orElseThrow(() -> new ResourceNotFoundException("Assembly not found: " + request.assemblyId()));
        Part part = new Part();
        part.setAssembly(assembly);
        part.setPartNumber(request.partNumber());
        part.setSerialNumber(request.serialNumber());
        part.setNomenclature(request.nomenclature());
        part.setManufacturer(request.manufacturer());
        part.setStatus(request.status() == null ? PartStatus.INSTALLED : request.status());
        part.setTsnHours(request.tsnHours() == null ? BigDecimal.ZERO : request.tsnHours());
        part.setCsnCycles(request.csnCycles() == null ? 0 : request.csnCycles());
        part.setTsoHours(request.tsoHours() == null ? BigDecimal.ZERO : request.tsoHours());
        part.setLifeLimitHours(request.lifeLimitHours());
        part.setLifeLimitCycles(request.lifeLimitCycles());
        part.setLifeLimitDate(request.lifeLimitDate());
        // A part is life-limited when any of the three limits is set.
        part.setLifeLimited(request.lifeLimitHours() != null
                || request.lifeLimitCycles() != null
                || request.lifeLimitDate() != null);
        part.setReleaseCertNumber(request.releaseCertNumber());
        part.setInstalledDate(request.installedDate());
        part.setCreatedAt(LocalDateTime.now());
        return toPartDto(partRepository.save(part));
    }

    @Override
    public List<PartDto> listParts(Boolean lifeLimited) {
        List<Part> parts = lifeLimited != null
                ? partRepository.findByLifeLimited(lifeLimited)
                : partRepository.findAll();
        return parts.stream().map(this::toPartDto).toList();
    }

    @Override
    public List<PartDto> listPartsByAsset(Long assetId) {
        return partRepository.findByAssemblyAssetId(assetId).stream()
                .map(this::toPartDto).toList();
    }

    private PartDto toPartDto(Part p) {
        return new PartDto(p.getId(), p.getPartNumber(), p.getSerialNumber(), p.getNomenclature(),
                p.getManufacturer(), p.getStatus(), p.getLifeLimitHours(), p.getLifeLimitCycles(),
                p.getLifeLimitDate(), p.getLifeLimited(), p.getTsnHours(), p.getCsnCycles());
    }

    @Override
    public List<CannibalizationDto> listCannibalizations(Long assetId) {
        List<Cannibalization> rows;
        if (assetId == null) {
            rows = cannibalizationRepository.findAll();
        } else {
            // An asset can appear on either side of a cannibalization; merge both sides without duplicates.
            Map<Long, Cannibalization> byId = new LinkedHashMap<>();
            for (Cannibalization c : cannibalizationRepository.findByReceivingAssetId(assetId)) {
                byId.put(c.getId(), c);
            }
            for (Cannibalization c : cannibalizationRepository.findByDonorAssetId(assetId)) {
                byId.put(c.getId(), c);
            }
            rows = new ArrayList<>(byId.values());
        }
        rows.sort(Comparator.comparing(Cannibalization::getId));
        List<CannibalizationDto> result = new ArrayList<>();
        for (Cannibalization c : rows) {
            result.add(toDto(c));
        }
        return result;
    }

    @Override
    public List<CarryForwardDto> listCarryForwards(Long assetId) {
        List<CarryForward> rows = assetId == null
                ? carryForwardRepository.findAll()
                : carryForwardRepository.findByAssetId(assetId);
        rows.sort(Comparator.comparing(CarryForward::getId));
        List<CarryForwardDto> result = new ArrayList<>();
        for (CarryForward cf : rows) {
            result.add(toDto(cf));
        }
        return result;
    }

    @Override
    @Transactional
    public CarryForwardDto recordCarryForward(Defect defect, String reason,
                                              LocalDate carriedFromDate, CarryForwardStatus status) {
        CarryForward cf = new CarryForward();
        cf.setDefect(defect);
        cf.setAsset(defect.getAsset());
        cf.setReason(reason);
        cf.setCarriedFromDate(carriedFromDate == null ? LocalDate.now() : carriedFromDate);
        cf.setStatusSymbol(defect.getStatusSymbol());
        cf.setStatus(status);
        cf.setCreatedDate(LocalDate.now());
        return toDto(carryForwardRepository.save(cf));
    }

    private CannibalizationDto toDto(Cannibalization c) {
        Part part = c.getPart();
        return new CannibalizationDto(
                c.getId(),
                c.getCannibalizationNumber(),
                c.getDonorAsset() == null ? null : c.getDonorAsset().getCode(),
                c.getReceivingAsset() == null ? null : c.getReceivingAsset().getCode(),
                part == null ? null : part.getPartNumber(),
                part == null ? null : part.getSerialNumber(),
                part == null ? null : part.getNomenclature(),
                c.getReason(),
                c.getAuthorizationBy(),
                c.getAuthorizedDate(),
                c.getStatus(),
                c.getRemovedDate(),
                c.getInstalledDate());
    }

    private CarryForwardDto toDto(CarryForward cf) {
        return new CarryForwardDto(
                cf.getId(),
                cf.getAsset() == null ? null : cf.getAsset().getCode(),
                cf.getDefect() == null ? null : cf.getDefect().getTitle(),
                cf.getReason(),
                cf.getCarriedFromDate(),
                cf.getStatusSymbol(),
                cf.getStatus(),
                cf.getCreatedDate());
    }
}
