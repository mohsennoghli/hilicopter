package ir.negahdar.heli.model.reference;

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
