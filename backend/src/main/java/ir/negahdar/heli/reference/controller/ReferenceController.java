package ir.negahdar.heli.reference.controller;

import ir.negahdar.heli.reference.model.ReferenceDto;
import ir.negahdar.heli.reference.model.ReferenceFile;
import ir.negahdar.heli.reference.model.ReferenceRequest;
import ir.negahdar.heli.reference.service.ReferenceService;
import jakarta.validation.Valid;
import java.io.IOException;
import java.util.List;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.InvalidMediaTypeException;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/references")
public class ReferenceController {

    private final ReferenceService referenceService;

    public ReferenceController(ReferenceService referenceService) {
        this.referenceService = referenceService;
    }

    @GetMapping
    public List<ReferenceDto> list() {
        return referenceService.listReferences();
    }

    @GetMapping("/{id}")
    public ReferenceDto get(@PathVariable Long id) {
        return referenceService.getReference(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReferenceDto create(@Valid @RequestBody ReferenceRequest request) {
        return referenceService.createReference(request);
    }

    @PutMapping("/{id}")
    public ReferenceDto update(@PathVariable Long id,
                               @Valid @RequestBody ReferenceRequest request) {
        return referenceService.updateReference(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        referenceService.deleteReference(id);
    }

    /** Upload the reference file (PDF/JPEG only, CH-35). */
    @PostMapping("/{id}/file")
    public ReferenceDto uploadFile(@PathVariable Long id,
                                   @RequestParam("file") MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Uploaded file is empty.");
        }
        try {
            return referenceService.uploadFile(id, file.getOriginalFilename(),
                    file.getContentType(), file.getBytes());
        } catch (IOException e) {
            throw new IllegalArgumentException("Failed to read uploaded file.");
        }
    }

    /** Download the stored reference file with its content type (CH-09/CH-35). */
    @GetMapping("/{id}/file")
    public ResponseEntity<byte[]> downloadFile(@PathVariable Long id) {
        ReferenceFile file = referenceService.downloadFile(id);
        MediaType mediaType;
        try {
            mediaType = file.contentType() == null || file.contentType().isBlank()
                    ? MediaType.APPLICATION_OCTET_STREAM
                    : MediaType.parseMediaType(file.contentType());
        } catch (InvalidMediaTypeException e) {
            mediaType = MediaType.APPLICATION_OCTET_STREAM;
        }
        String fileName = file.fileName() == null || file.fileName().isBlank()
                ? "reference" : file.fileName().replace("\"", "_");
        return ResponseEntity.ok()
                .contentType(mediaType)
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + fileName + "\"")
                .body(file.content());
    }
}
