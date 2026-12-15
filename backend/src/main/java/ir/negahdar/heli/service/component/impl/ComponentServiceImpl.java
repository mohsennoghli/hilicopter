package ir.negahdar.heli.service.component.impl;

import ir.negahdar.heli.exception.common.InvalidStateException;
import ir.negahdar.heli.exception.common.ResourceNotFoundException;
import ir.negahdar.heli.model.component.Cannibalization;
import ir.negahdar.heli.model.component.CannibalizationDto;
import ir.negahdar.heli.model.component.CannibalizationRequest;
import ir.negahdar.heli.model.component.CannibalizationStatus;
import ir.negahdar.heli.model.component.CannibalizationStatusRequest;
import ir.negahdar.heli.model.defect.CarryForward;
import ir.negahdar.heli.model.defect.CarryForwardDto;
import ir.negahdar.heli.model.defect.CarryForwardStatus;
import ir.negahdar.heli.model.component.Part;
import ir.negahdar.heli.model.component.PartDto;
import ir.negahdar.heli.model.component.PartRequest;
import ir.negahdar.heli.model.component.PartStatus;
import ir.negahdar.heli.repository.component.CannibalizationRepository;
import ir.negahdar.heli.repository.defect.CarryForwardRepository;
import ir.negahdar.heli.repository.component.PartRepository;
import ir.negahdar.heli.service.component.ComponentService;
import ir.negahdar.heli.model.defect.Defect;
import ir.negahdar.heli.model.component.Assembly;
import ir.negahdar.heli.model.component.AssemblyDto;
import ir.negahdar.heli.model.component.AssemblyRequest;
import ir.negahdar.heli.model.component.AssemblyType;
import ir.negahdar.heli.model.asset.Asset;
import ir.negahdar.heli.model.asset.HistoricalRecord;
import ir.negahdar.heli.model.asset.HistoricalRecordType;
import ir.negahdar.heli.repository.component.AssemblyRepository;
import ir.negahdar.heli.repository.asset.HistoricalRecordRepository;
import ir.negahdar.heli.service.asset.AssetService;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ComponentServiceImpl implements ComponentService {

    private final PartRepository partRepository;
    private final CannibalizationRepository cannibalizationRepository;
    private final CarryForwardRepository carryForwardRepository;
    private final AssemblyRepository assemblyRepository;
    private final HistoricalRecordRepository historicalRecordRepository;
    private final AssetService assetService;

    public ComponentServiceImpl(PartRepository partRepository,
                                CannibalizationRepository cannibalizationRepository,
                                CarryForwardRepository carryForwardRepository,
                                AssemblyRepository assemblyRepository,
                                HistoricalRecordRepository historicalRecordRepository,
                                AssetService assetService) {
        this.partRepository = partRepository;
        this.cannibalizationRepository = cannibalizationRepository;
        this.carryForwardRepository = carryForwardRepository;
        this.assemblyRepository = assemblyRepository;
        this.historicalRecordRepository = historicalRecordRepository;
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
        Part part = new Part();
        applyPartRequest(part, request);
        part.setCreatedAt(LocalDateTime.now());
        return toPartDto(partRepository.save(part));
    }

    @Override
    @Transactional
    public PartDto updatePart(Long id, PartRequest request) {
        Part part = findPartById(id);
        partRepository.findBySerialNumber(request.serialNumber())
                .filter(other -> !other.getId().equals(id))
                .ifPresent(other -> {
                    throw new InvalidStateException(
                            "Serial number already exists: " + request.serialNumber());
                });
        applyPartRequest(part, request);
        return toPartDto(partRepository.save(part));
    }

    @Override
    @Transactional
    public void deletePart(Long id) {
        Part part = findPartById(id);
        try {
            partRepository.delete(part);
            partRepository.flush();
        } catch (DataIntegrityViolationException e) {
            throw new InvalidStateException("Part " + part.getSerialNumber()
                    + " is referenced by other records and cannot be deleted.");
        }
    }

    /** Copy the editable part fields from the request onto the entity. */
    private void applyPartRequest(Part part, PartRequest request) {
        Assembly assembly = assemblyRepository.findById(request.assemblyId())
                .orElseThrow(() -> new ResourceNotFoundException("Assembly not found: " + request.assemblyId()));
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
    }

    @Override
    @Transactional
    public AssemblyDto createAssembly(AssemblyRequest request) {
        if (assemblyRepository.findByCode(request.code()).isPresent()) {
            throw new InvalidStateException("Assembly code already exists: " + request.code());
        }
        Asset asset = assetService.findById(request.assetId());
        Assembly assembly = new Assembly();
        assembly.setAsset(asset);
        assembly.setCreatedAt(LocalDateTime.now());
        applyAssemblyRequest(assembly, request);
        return toAssemblyDto(assemblyRepository.save(assembly));
    }

    @Override
    @Transactional
    public AssemblyDto updateAssembly(Long id, AssemblyRequest request) {
        Assembly assembly = assemblyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Assembly not found: " + id));
        assemblyRepository.findByCode(request.code())
                .filter(other -> !other.getId().equals(id))
                .ifPresent(other -> {
                    throw new InvalidStateException("Assembly code already exists: " + request.code());
                });
        applyAssemblyRequest(assembly, request);
        return toAssemblyDto(assemblyRepository.save(assembly));
    }

    @Override
    @Transactional
    public void deleteAssembly(Long id) {
        Assembly assembly = assemblyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Assembly not found: " + id));
        if (assemblyRepository.existsByParentAssemblyId(id)) {
            throw new InvalidStateException("Assembly " + assembly.getCode()
                    + " still has sub-assemblies and cannot be deleted.");
        }
        if (!partRepository.findByAssemblyId(id).isEmpty()) {
            throw new InvalidStateException("Assembly " + assembly.getCode()
                    + " still has registered parts and cannot be deleted.");
        }
        assemblyRepository.delete(assembly);
    }

    /** Copy the editable assembly fields, validating the parent link. */
    private void applyAssemblyRequest(Assembly assembly, AssemblyRequest request) {
        Assembly parent = null;
        if (request.parentAssemblyId() != null) {
            parent = assemblyRepository.findById(request.parentAssemblyId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Assembly not found: " + request.parentAssemblyId()));
            if (parent.getAsset() == null || assembly.getAsset() == null
                    || !parent.getAsset().getId().equals(assembly.getAsset().getId())) {
                throw new InvalidStateException(
                        "Parent assembly belongs to another aircraft.");
            }
            // The parent must not be the assembly itself or its descendant.
            for (Assembly p = parent; p != null; p = p.getParentAssembly()) {
                if (assembly.getId() != null && assembly.getId().equals(p.getId())) {
                    throw new InvalidStateException(
                            "An assembly cannot be placed under itself or its sub-assembly.");
                }
            }
        }
        assembly.setParentAssembly(parent);
        assembly.setName(request.name());
        assembly.setAssemblyType(request.assemblyType() == null
                ? (parent == null ? AssemblyType.MAJOR_ASSEMBLY : AssemblyType.SUB_ASSEMBLY)
                : request.assemblyType());
        assembly.setPosition(request.position());
        assembly.setCode(request.code());
    }

    private AssemblyDto toAssemblyDto(Assembly a) {
        return new AssemblyDto(a.getId(), a.getName(), a.getAssemblyType(),
                a.getPosition(), a.getCode(), List.of());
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
                p.getLifeLimitDate(), p.getLifeLimited(), p.getTsnHours(), p.getCsnCycles(),
                p.getAssembly() == null ? null : p.getAssembly().getName(),
                p.getAssembly() == null ? null : p.getAssembly().getPosition(),
                p.getAssembly() == null || p.getAssembly().getAsset() == null
                        ? null : p.getAssembly().getAsset().getId(),
                p.getAssembly() == null ? null : p.getAssembly().getId(),
                p.getTsoHours(), p.getReleaseCertNumber(), p.getInstalledDate());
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
        c.setDonorAssemblyName(part.getAssembly().getName());
        c.setCreatedAt(LocalDateTime.now());
        // Recording alone does not move the part: it stays on the donor's assembly
        // until the cannibalization reaches INSTALLED (see updateCannibalizationStatus).
        return toDto(cannibalizationRepository.save(c));
    }

    /**
     * Allowed next statuses per current status. COMPLETED and CANCELLED are
     * terminal; there is no way back from them and no skipping ahead
     * (e.g. REQUESTED cannot jump straight to INSTALLED).
     */
    private static final Map<CannibalizationStatus, Set<CannibalizationStatus>> ALLOWED_TRANSITIONS =
            new EnumMap<>(Map.of(
                    CannibalizationStatus.REQUESTED,
                            EnumSet.of(CannibalizationStatus.AUTHORIZED, CannibalizationStatus.CANCELLED),
                    CannibalizationStatus.AUTHORIZED,
                            EnumSet.of(CannibalizationStatus.REMOVED, CannibalizationStatus.CANCELLED),
                    CannibalizationStatus.REMOVED,
                            EnumSet.of(CannibalizationStatus.INSTALLED),
                    CannibalizationStatus.INSTALLED,
                            EnumSet.of(CannibalizationStatus.COMPLETED),
                    CannibalizationStatus.COMPLETED, EnumSet.noneOf(CannibalizationStatus.class),
                    CannibalizationStatus.CANCELLED, EnumSet.noneOf(CannibalizationStatus.class)));

    @Override
    @Transactional
    public CannibalizationDto updateCannibalizationStatus(Long id, CannibalizationStatusRequest request) {
        Cannibalization c = cannibalizationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cannibalization not found: " + id));
        CannibalizationStatus target = request.status();
        Set<CannibalizationStatus> allowed = c.getStatus() == null
                ? Set.of()
                : ALLOWED_TRANSITIONS.getOrDefault(c.getStatus(), Set.of());
        if (!allowed.contains(target)) {
            throw new InvalidStateException("Cannibalization " + c.getCannibalizationNumber()
                    + " cannot move from " + c.getStatus() + " to " + target + ".");
        }
        switch (target) {
            case AUTHORIZED -> {
                if (c.getAuthorizedDate() == null) {
                    c.setAuthorizedDate(LocalDate.now());
                }
            }
            case REMOVED -> removePartFromDonor(c);
            case INSTALLED -> installPartOnReceiver(c);
            case COMPLETED, CANCELLED -> {
                // Terminal states: no part movement, no history entry.
            }
            case REQUESTED -> {
                // Unreachable: no transition leads back to REQUESTED.
            }
        }
        c.setStatus(target);
        return toDto(cannibalizationRepository.save(c));
    }

    /**
     * REMOVED: the part leaves the donor aircraft. Choice: the part's
     * assembly is cleared (assembly = null) instead of adding a REMOVED
     * part state — PartStatus has no REMOVED value, and a null assembly
     * already means "not installed on any aircraft" everywhere else in the
     * code (see createCannibalization's donor check). The part becomes a
     * SERVICEABLE spare awaiting installation on the receiver. A REMOVAL
     * history entry is recorded on the donor, following the seeded
     * CANN-0001 wording. The donor assembly name is kept on the
     * cannibalization (V20 donor_assembly_name) so the INSTALLED step can
     * still find the matching receiver assembly after the part's own
     * assembly link is cleared.
     */
    private void removePartFromDonor(Cannibalization c) {
        Part part = c.getPart();
        Asset donor = c.getDonorAsset();
        if (part.getAssembly() == null || part.getAssembly().getAsset() == null
                || !part.getAssembly().getAsset().getId().equals(donor.getId())) {
            throw new InvalidStateException("Part " + part.getPartNumber() + " (" + part.getSerialNumber()
                    + ") is no longer installed on the donor aircraft " + donor.getCode()
                    + "; it cannot be removed for " + c.getCannibalizationNumber() + ".");
        }
        if (c.getRemovedDate() == null) {
            c.setRemovedDate(LocalDate.now());
        }
        if (c.getDonorAssemblyName() == null) {
            c.setDonorAssemblyName(part.getAssembly().getName());
        }
        part.setAssembly(null);
        part.setStatus(PartStatus.SERVICEABLE);
        partRepository.save(part);
        recordHistory(donor, part, HistoricalRecordType.REMOVAL,
                part.getNomenclature() + " " + part.getSerialNumber()
                        + " removed for cannibalization to " + c.getReceivingAsset().getCode()
                        + " (" + c.getCannibalizationNumber() + ").",
                c.getCannibalizationNumber());
    }

    /**
     * INSTALLED: the part actually moves onto the receiving aircraft.
     * The receiving assembly is the one with the same name as the donor
     * assembly the part came from. Choice when the receiver has no such
     * assembly: CREATE it (copying name, type and position from the donor
     * assembly) instead of rejecting with 409 — the part must never be
     * silently dropped, and blocking the install would strand a removed
     * part with nowhere to go. The new assembly is a root assembly (no
     * parent) and gets a unique code derived from the donor assembly code
     * plus the receiving aircraft code.
     */
    private void installPartOnReceiver(Cannibalization c) {
        Part part = c.getPart();
        Asset receiving = c.getReceivingAsset();
        if (part.getAssembly() != null) {
            throw new InvalidStateException("Part " + part.getPartNumber() + " (" + part.getSerialNumber()
                    + ") is still installed on an aircraft; it must be REMOVED before it can be installed for "
                    + c.getCannibalizationNumber() + ".");
        }
        String donorAssemblyName = c.getDonorAssemblyName();
        if (donorAssemblyName == null) {
            // Legacy rows created before V20, or created directly in
            // INSTALLED state without ever passing through REMOVED: the
            // donor assembly is unknowable, so fail loudly instead of
            // guessing where the part belongs on the receiver.
            throw new InvalidStateException("Donor assembly of " + c.getCannibalizationNumber()
                    + " is unknown; move it through REMOVED first.");
        }
        if (c.getRemovedDate() == null) {
            // Records created directly in REMOVED/INSTALLED state (the create
            // form allows any status) may have no removed date; stamp it now
            // so the removal date is never left blank after an install.
            c.setRemovedDate(LocalDate.now());
        }
        c.setInstalledDate(LocalDate.now());
        Assembly target = findOrCreateReceiverAssembly(c.getDonorAsset(), receiving, donorAssemblyName);
        part.setAssembly(target);
        part.setStatus(PartStatus.INSTALLED);
        part.setInstalledDate(LocalDate.now());
        part.setHoursAtInstall(receiving.getTotalHours());
        part.setCyclesAtInstall(receiving.getTotalCycles());
        partRepository.save(part);
        recordHistory(receiving, part, HistoricalRecordType.INSTALLATION,
                part.getNomenclature() + " " + part.getSerialNumber()
                        + " installed from " + c.getDonorAsset().getCode()
                        + " by cannibalization (" + c.getCannibalizationNumber() + ").",
                c.getCannibalizationNumber());
    }

    /**
     * Find the receiver assembly with the same name as the donor assembly;
     * create it (as a root assembly copying the donor's name, type and
     * position) when the receiver has none — see installPartOnReceiver.
     */
    private Assembly findOrCreateReceiverAssembly(Asset donor, Asset receiving, String donorAssemblyName) {
        for (Assembly a : assemblyRepository.findByAssetId(receiving.getId())) {
            if (a.getName() != null && a.getName().equalsIgnoreCase(donorAssemblyName)) {
                return a;
            }
        }
        Assembly donorAssembly = null;
        for (Assembly a : assemblyRepository.findByAssetId(donor.getId())) {
            if (a.getName() != null && a.getName().equalsIgnoreCase(donorAssemblyName)) {
                donorAssembly = a;
                break;
            }
        }
        Assembly created = new Assembly();
        created.setAsset(receiving);
        created.setParentAssembly(null);
        created.setName(donorAssemblyName);
        if (donorAssembly != null) {
            created.setAssemblyType(donorAssembly.getAssemblyType());
            created.setPosition(donorAssembly.getPosition());
        }
        created.setCode(nextAssemblyCode(donorAssembly, receiving.getCode()));
        created.setCreatedAt(LocalDateTime.now());
        return assemblyRepository.save(created);
    }

    /**
     * Unique assembly code: donor assembly code + receiving aircraft code
     * (e.g. ASM-HYD-002-HELI-001), with a numeric suffix on collision.
     * Falls back to ASM-&lt;receiving code&gt;-CANN when the donor assembly
     * itself cannot be found (defensive; normally unreachable).
     */
    private String nextAssemblyCode(Assembly donorAssembly, String receivingCode) {
        String base = donorAssembly != null && donorAssembly.getCode() != null
                ? donorAssembly.getCode() + "-" + receivingCode
                : "ASM-" + receivingCode + "-CANN";
        String code = base;
        int suffix = 2;
        while (assemblyRepository.findByCode(code).isPresent()) {
            code = base + "-" + suffix++;
        }
        return code;
    }

    /** One historical_records row, following the seeded CANN-0001 entries. */
    private void recordHistory(Asset asset, Part part, HistoricalRecordType type,
                               String description, String reference) {
        HistoricalRecord record = new HistoricalRecord();
        record.setAsset(asset);
        record.setPart(part);
        record.setRecordType(type);
        record.setEventDate(LocalDate.now());
        record.setDescription(description);
        record.setHoursAtEvent(asset.getTotalHours());
        record.setCyclesAtEvent(asset.getTotalCycles());
        record.setReference(reference);
        record.setCreatedAt(LocalDateTime.now());
        historicalRecordRepository.save(record);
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
