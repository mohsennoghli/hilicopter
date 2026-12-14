package ir.negahdar.heli.reference.service;

import ir.negahdar.heli.reference.model.Reference;
import ir.negahdar.heli.reference.model.ReferenceDto;
import ir.negahdar.heli.reference.model.ReferenceFile;
import ir.negahdar.heli.reference.model.ReferenceRequest;
import java.util.List;

/** Reference master operations: CRUD, file upload/download, guarded delete. */
public interface ReferenceService {

    List<ReferenceDto> listReferences();

    ReferenceDto getReference(Long id);

    ReferenceDto createReference(ReferenceRequest request);

    ReferenceDto updateReference(Long id, ReferenceRequest request);

    /**
     * Delete a reference. Refuses when the reference is used by an
     * inspection item, an inspection or a template (CH-36).
     */
    void deleteReference(Long id);

    /**
     * Store an uploaded file (PDF/JPEG only) on the reference.
     * The bytes are Base64-encoded into the database; the file name and
     * content type come from the upload.
     */
    ReferenceDto uploadFile(Long id, String fileName, String contentType, byte[] content);

    /** The stored file of a reference, for download. */
    ReferenceFile downloadFile(Long id);
}
