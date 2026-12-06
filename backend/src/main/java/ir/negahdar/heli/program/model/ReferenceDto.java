package ir.negahdar.heli.program.model;

/** Reference master, without the file bytes (see hasFile). */
public record ReferenceDto(
        Long id,
        String referenceCode,
        String fileName,
        String fileSummary,
        boolean hasFile) {
}
