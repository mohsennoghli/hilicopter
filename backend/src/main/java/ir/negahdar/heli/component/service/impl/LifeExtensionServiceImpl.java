package ir.negahdar.heli.component.service.impl;

import ir.negahdar.heli.common.exception.InvalidStateException;
import ir.negahdar.heli.common.exception.ResourceNotFoundException;
import ir.negahdar.heli.component.model.ExtensionBasis;
import ir.negahdar.heli.component.model.LifeExtension;
import ir.negahdar.heli.component.model.LifeExtensionDto;
import ir.negahdar.heli.component.model.LifeExtensionRequest;
import ir.negahdar.heli.component.model.LifeExtensionStatus;
import ir.negahdar.heli.component.model.LifeExtensionStatusRequest;
import ir.negahdar.heli.component.model.Part;
import ir.negahdar.heli.component.repository.LifeExtensionRepository;
import ir.negahdar.heli.component.repository.PartRepository;
import ir.negahdar.heli.component.service.LifeExtensionService;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class LifeExtensionServiceImpl implements LifeExtensionService {

    private final LifeExtensionRepository lifeExtensionRepository;
    private final PartRepository partRepository;

    public LifeExtensionServiceImpl(LifeExtensionRepository lifeExtensionRepository,
                                    PartRepository partRepository) {
        this.lifeExtensionRepository = lifeExtensionRepository;
        this.partRepository = partRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<LifeExtensionDto> list(Long partId, Long assetId) {
        List<LifeExtension> extensions;
        if (partId != null) {
            extensions = lifeExtensionRepository.findByPartId(partId);
        } else if (assetId != null) {
            extensions = lifeExtensionRepository.findByPartAssemblyAssetId(assetId);
        } else {
            extensions = lifeExtensionRepository.findAll();
        }
        return extensions.stream().map(this::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public LifeExtensionDto getById(Long id) {
        return toDto(findById(id));
    }

    @Override
    public LifeExtensionDto create(LifeExtensionRequest request) {
        Part part = findPart(request.partId());
        if (!Boolean.TRUE.equals(part.getLifeLimited())) {
            throw new InvalidStateException("Life extension is only allowed for life-limited parts: "
                    + part.getSerialNumber());
        }
        if (request.newLimitHours() == null && request.newLimitCycles() == null && request.newLimitDate() == null) {
            throw new InvalidStateException("At least one new limit (hours, cycles or date) is required");
        }
        checkNotShortened(part.getLifeLimitHours(), request.newLimitHours(), "hours");
        checkNotShortened(part.getLifeLimitCycles(), request.newLimitCycles(), "cycles");
        if (request.newLimitDate() != null && part.getLifeLimitDate() != null
                && request.newLimitDate().isBefore(part.getLifeLimitDate())) {
            throw new InvalidStateException("New life limit date must not be before the current limit date");
        }
        LifeExtension extension = new LifeExtension();
        extension.setPart(part);
        extension.setPreviousLimitHours(part.getLifeLimitHours());
        extension.setPreviousLimitCycles(part.getLifeLimitCycles());
        extension.setPreviousLimitDate(part.getLifeLimitDate());
        extension.setNewLimitHours(request.newLimitHours());
        extension.setNewLimitCycles(request.newLimitCycles());
        extension.setNewLimitDate(request.newLimitDate());
        extension.setReason(request.reason());
        extension.setBasis(request.basis());
        extension.setAuthority(request.authority());
        extension.setAuthorityReference(request.authorityReference());
        extension.setApprovedBy(request.approvedBy());
        extension.setApprovedDate(request.approvedDate());
        extension.setEffectiveDate(request.effectiveDate());
        extension.setStatus(request.status() == null ? LifeExtensionStatus.REQUESTED : request.status());
        if (extension.getStatus() == LifeExtensionStatus.APPROVED) {
            checkApprovalRequirements(extension);
        }
        extension.setCreatedAt(LocalDateTime.now());
        LifeExtension saved = lifeExtensionRepository.save(extension);
        if (saved.getStatus() == LifeExtensionStatus.APPROVED) {
            applyToPart(part, saved);
        }
        return toDto(saved);
    }

    @Override
    public LifeExtensionDto updateStatus(Long id, LifeExtensionStatusRequest request) {
        LifeExtension extension = findById(id);
        if (extension.getStatus() != LifeExtensionStatus.REQUESTED) {
            throw new InvalidStateException("Only a REQUESTED life extension can change status: "
                    + extension.getStatus());
        }
        extension.setStatus(request.status());
        if (extension.getStatus() == LifeExtensionStatus.APPROVED) {
            checkApprovalRequirements(extension);
        }
        LifeExtension saved = lifeExtensionRepository.save(extension);
        if (saved.getStatus() == LifeExtensionStatus.APPROVED) {
            applyToPart(saved.getPart(), saved);
        }
        return toDto(saved);
    }

    /**
     * Approval is AMCOM-directive-driven, not a unit-level act: an approved
     * extension MUST cite the AMCOM directive number (authorityReference)
     * and have basis ENGINEERING_ORDER. See the full-process research
     * report — no general routine life-extension procedure was found; only
     * AMCOM-directive-driven extension exists.
     */
    private void checkApprovalRequirements(LifeExtension extension) {
        if (extension.getAuthorityReference() == null || extension.getAuthorityReference().isBlank()) {
            throw new InvalidStateException("Life extension approval requires an AMCOM directive number (authorityReference).");
        }
        if (extension.getBasis() != ExtensionBasis.ENGINEERING_ORDER) {
            throw new InvalidStateException("Life extension approval requires basis ENGINEERING_ORDER (AMCOM engineering order).");
        }
    }

    /** An approved extension moves the part's own limits to the new values;
     *  the extension record keeps the previous limits as history. */
    private void applyToPart(Part part, LifeExtension extension) {
        if (extension.getNewLimitHours() != null) {
            part.setLifeLimitHours(extension.getNewLimitHours());
        }
        if (extension.getNewLimitCycles() != null) {
            part.setLifeLimitCycles(extension.getNewLimitCycles());
        }
        if (extension.getNewLimitDate() != null) {
            part.setLifeLimitDate(extension.getNewLimitDate());
        }
        partRepository.save(part);
    }

    private void checkNotShortened(Number current, Number next, String unit) {
        if (current != null && next != null && next.doubleValue() < current.doubleValue()) {
            throw new InvalidStateException("New life limit (" + unit + ") must not be below the current limit");
        }
    }

    private Part findPart(Long partId) {
        return partRepository.findById(partId)
                .orElseThrow(() -> new ResourceNotFoundException("Part not found: " + partId));
    }

    private LifeExtension findById(Long id) {
        return lifeExtensionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Life extension not found: " + id));
    }

    private LifeExtensionDto toDto(LifeExtension e) {
        Part p = e.getPart();
        return new LifeExtensionDto(e.getId(), p.getId(), p.getPartNumber(), p.getSerialNumber(),
                p.getNomenclature(), e.getPreviousLimitHours(), e.getPreviousLimitCycles(),
                e.getPreviousLimitDate(), e.getNewLimitHours(), e.getNewLimitCycles(),
                e.getNewLimitDate(), e.getReason(), e.getBasis(), e.getAuthority(),
                e.getAuthorityReference(), e.getApprovedBy(), e.getApprovedDate(),
                e.getEffectiveDate(), e.getStatus());
    }
}
