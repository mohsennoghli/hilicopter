package ir.negahdar.heli.service.reference.impl;

import ir.negahdar.heli.exception.common.InvalidStateException;
import ir.negahdar.heli.exception.common.ResourceNotFoundException;
import ir.negahdar.heli.model.reference.Reference;
import ir.negahdar.heli.model.reference.ReferenceDto;
import ir.negahdar.heli.model.reference.ReferenceFile;
import ir.negahdar.heli.model.reference.ReferenceRequest;
import ir.negahdar.heli.repository.program.InspectionItemRepository;
import ir.negahdar.heli.repository.program.InspectionRepository;
import ir.negahdar.heli.repository.program.InspectionTemplateRepository;
import ir.negahdar.heli.repository.reference.ReferenceRepository;
import ir.negahdar.heli.service.reference.ReferenceService;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ReferenceServiceImpl implements ReferenceService {

    private static final Set<String> ALLOWED_CONTENT_TYPES = Set.of("application/pdf", "image/jpeg", "image/jpg");
    private static final Set<String> ALLOWED_EXTENSIONS = Set.of("pdf", "jpg", "jpeg");

    private final ReferenceRepository referenceRepository;
    private final InspectionItemRepository inspectionItemRepository;
    private final InspectionRepository inspectionRepository;
    private final InspectionTemplateRepository inspectionTemplateRepository;

    public ReferenceServiceImpl(ReferenceRepository referenceRepository,
                                InspectionItemRepository inspectionItemRepository,
                                InspectionRepository inspectionRepository,
                                InspectionTemplateRepository inspectionTemplateRepository) {
        this.referenceRepository = referenceRepository;
        this.inspectionItemRepository = inspectionItemRepository;
        this.inspectionRepository = inspectionRepository;
        this.inspectionTemplateRepository = inspectionTemplateRepository;
    }

    @Override
    public List<ReferenceDto> listReferences() {
        return referenceRepository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    public ReferenceDto getReference(Long id) {
        return toDto(findById(id));
    }

    @Override
    @Transactional
    public ReferenceDto createReference(ReferenceRequest request) {
        String code = request.referenceCode().trim();
        if (referenceRepository.findByReferenceCode(code).isPresent()) {
            throw new InvalidStateException("Reference code already exists: " + code);
        }
        Reference reference = new Reference();
        apply(reference, request);
        reference.setCreatedAt(LocalDateTime.now());
        return toDto(referenceRepository.save(reference));
    }

    @Override
    @Transactional
    public ReferenceDto updateReference(Long id, ReferenceRequest request) {
        Reference reference = findById(id);
        String code = request.referenceCode().trim();
        if (!reference.getReferenceCode().equals(code)
                && referenceRepository.findByReferenceCode(code).isPresent()) {
            throw new InvalidStateException("Reference code already exists: " + code);
        }
        apply(reference, request);
        return toDto(referenceRepository.save(reference));
    }

    @Override
    @Transactional
    public void deleteReference(Long id) {
        Reference reference = findById(id);
        String code = reference.getReferenceCode();
        List<String> usedBy = new ArrayList<>();
        long items = inspectionItemRepository.countByReferenceReferenceCode(code);
        if (items > 0) {
            usedBy.add(items + " inspection item(s)");
        }
        long inspections = inspectionRepository.countByReferenceReferenceCode(code);
        if (inspections > 0) {
            usedBy.add(inspections + " inspection(s)");
        }
        long templates = inspectionTemplateRepository.countByReferenceReferenceCode(code);
        if (templates > 0) {
            usedBy.add(templates + " inspection template(s)");
        }
        if (!usedBy.isEmpty()) {
            throw new InvalidStateException("Reference " + code + " is used by "
                    + String.join(", ", usedBy) + "; remove those first.");
        }
        referenceRepository.delete(reference);
    }

    @Override
    @Transactional
    public ReferenceDto uploadFile(Long id, String fileName, String contentType, byte[] content) {
        Reference reference = findById(id);
        if (content == null || content.length == 0) {
            throw new IllegalArgumentException("Uploaded file is empty.");
        }
        if (!isAllowedFile(fileName, contentType)) {
            throw new IllegalArgumentException("Only PDF and JPEG files are accepted.");
        }
        reference.setFileContentBase64(Base64.getEncoder().encodeToString(content));
        reference.setFileContentType(contentType);
        if (fileName != null && !fileName.isBlank()) {
            reference.setFileName(fileName.trim());
        }
        return toDto(referenceRepository.save(reference));
    }

    @Override
    public ReferenceFile downloadFile(Long id) {
        Reference reference = findById(id);
        if (reference.getFileContentBase64() == null) {
            throw new ResourceNotFoundException("No file uploaded for reference: " + reference.getReferenceCode());
        }
        byte[] bytes;
        try {
            bytes = Base64.getDecoder().decode(reference.getFileContentBase64());
        } catch (IllegalArgumentException e) {
            throw new IllegalStateException("Stored file for reference " + reference.getReferenceCode() + " is corrupted.");
        }
        return new ReferenceFile(reference.getFileName(), reference.getFileContentType(), bytes);
    }

    /**
     * A file is accepted only when its extension is PDF/JPEG and, when the
     * browser sent a content type, that type is PDF/JPEG as well.
     */
    private boolean isAllowedFile(String fileName, String contentType) {
        String extension = "";
        if (fileName != null) {
            int dot = fileName.lastIndexOf('.');
            if (dot >= 0 && dot < fileName.length() - 1) {
                extension = fileName.substring(dot + 1).toLowerCase(Locale.ROOT);
            }
        }
        if (!ALLOWED_EXTENSIONS.contains(extension)) {
            return false;
        }
        return contentType == null || contentType.isBlank()
                || ALLOWED_CONTENT_TYPES.contains(contentType.toLowerCase(Locale.ROOT).split(";")[0].trim());
    }

    private Reference findById(Long id) {
        return referenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reference not found: " + id));
    }

    private void apply(Reference reference, ReferenceRequest request) {
        reference.setReferenceCode(request.referenceCode().trim());
        reference.setFileName(trimOrNull(request.fileName()));
        reference.setFileSummary(trimOrNull(request.fileSummary()));
    }

    private String trimOrNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }

    private ReferenceDto toDto(Reference r) {
        return new ReferenceDto(r.getId(), r.getReferenceCode(), r.getFileName(),
                r.getFileSummary(), r.getFileContentBase64() != null,
                r.getSourceUrl(), r.getKind(), r.getCoveredTypes());
    }
}
