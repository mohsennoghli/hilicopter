package ir.negahdar.heli.reference.model;

/** Reference master, without the file bytes (see hasFile). */
public record ReferenceDto(
        Long id,
        String referenceCode,
        String fileName,
        String fileSummary,
        boolean hasFile,
        String sourceUrl,
        String kind,
        String coveredTypes) {
}
