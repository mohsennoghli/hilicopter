package ir.negahdar.heli.component.service.impl;

import ir.negahdar.heli.common.exception.InvalidStateException;
import ir.negahdar.heli.common.exception.ResourceNotFoundException;
import ir.negahdar.heli.component.model.Cannibalization;
import ir.negahdar.heli.component.model.CannibalizationDto;
import ir.negahdar.heli.component.model.CannibalizationRequest;
import ir.negahdar.heli.component.model.CannibalizationStatus;
import ir.negahdar.heli.component.model.CarryForward;
import ir.negahdar.heli.component.model.CarryForwardDto;
import ir.negahdar.heli.component.model.CarryForwardStatus;
import ir.negahdar.heli.component.model.Part;
import ir.negahdar.heli.component.model.PartDto;
import ir.negahdar.heli.component.model.PartRequest;
import ir.negahdar.heli.component.model.PartStatus;
import ir.negahdar.heli.component.repository.CannibalizationRepository;
import ir.negahdar.heli.component.repository.CarryForwardRepository;
import ir.negahdar.heli.component.repository.PartRepository;
import ir.negahdar.heli.component.service.ComponentService;
import ir.negahdar.heli.defect.model.Defect;
import ir.negahdar.heli.unititem.model.Assembly;
import ir.negahdar.heli.unititem.model.Asset;
import ir.negahdar.heli.unititem.repository.AssemblyRepository;
import ir.negahdar.heli.unititem.service.AssetService;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ComponentServiceImpl implements ComponentService {

    private final PartRepository partRepository;
    private final CannibalizationRepository cannibalizationRepository;
    private final CarryForwardRepository carryForwardRepository;
    private final AssemblyRepository assemblyRepository;
    private final AssetService assetService;

    public ComponentServiceImpl(PartRepository partRepository,
                                CannibalizationRepository cannibalizationRepository,
                                CarryForwardRepository carryForwardRepository,
                                AssemblyRepository assemblyRepository,
                                AssetService assetService) {
        this.partRepository = partRepository;
        this.cannibalizationRepository = cannibalizationRepository;
        this.carryForwardRepository = carryForwardRepository;
        this.assemblyRepository = assemblyRepository;
        this.assetService = assetService;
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
    @Transactional
    public CannibalizationDto createCannibalization(CannibalizationRequest request) {
        Asset donor = assetService.findById(request.donorAssetId());
        Asset receiving = assetService.findById(request.receivingAssetId());
        if (donor.getId().equals(receiving.getId())) {
            throw new InvalidStateException("Donor and receiving aircraft must be different.");
        }
        Part part = partRepository.findById(request.partId())
                .orElseThrow(() -> new ResourceNotFoundException("Part not found: " + request.partId()));
        if (part.getAssembly() == null || part.getAssembly().getAsset() == null
                || !part.getAssembly().getAsset().getId().equals(donor.getId())) {
            throw new InvalidStateException("Part " + part.getPartNumber() + " (" + part.getSerialNumber()
                    + ") is not installed on the donor aircraft " + donor.getCode() + ".");
        }
        String number = request.cannibalizationNumber() == null || request.cannibalizationNumber().isBlank()
                ? nextCannibalizationNumber()
                : request.cannibalizationNumber().trim();
        if (cannibalizationRepository.findByCannibalizationNumber(number).isPresent()) {
            throw new InvalidStateException("Cannibalization number already exists: " + number);
        }
        Cannibalization c = new Cannibalization();
        c.setDonorAsset(donor);
        c.setReceivingAsset(receiving);
        c.setPart(part);
        c.setCannibalizationNumber(number);
        c.setReason(request.reason());
        c.setAuthorizationBy(request.authorizationBy());
        c.setAuthorizedDate(request.authorizedDate());
        c.setStatus(request.status() == null ? CannibalizationStatus.REQUESTED : request.status());
        c.setRemovedDate(request.removedDate());
        c.setInstalledDate(request.installedDate());
        c.setCreatedAt(LocalDateTime.now());
        // Recording alone does not move the part: it stays on the donor's assembly
        // until the cannibalization reaches INSTALLED (a future step).
        return toDto(cannibalizationRepository.save(c));
    }

    /**
     * Next free number of the form CANN-NNNN: one past the highest existing
     * CANN-&lt;digits&gt; number (other number formats are ignored).
     * The V1 cann_seq sequence is not used: it starts at 1 and the seed
     * already holds CANN-0001, so it would collide.
     */
    private String nextCannibalizationNumber() {
        int max = 0;
        for (Cannibalization c : cannibalizationRepository.findAll()) {
            String n = c.getCannibalizationNumber();
            if (n != null && n.matches("CANN-\\d+")) {
                max = Math.max(max, Integer.parseInt(n.substring(5)));
            }
        }
        return String.format("CANN-%04d", max + 1);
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
