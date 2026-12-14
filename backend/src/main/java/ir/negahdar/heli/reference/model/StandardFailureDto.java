package ir.negahdar.heli.reference.model;

/** Standard failure mode, as stored (see StandardFailure). */
public record StandardFailureDto(
        Long id,
        String code,
        String title,
        String systemArea,
        String ataChapter,
        String applicableTypes,
        String basis,
        String description,
        String sourceKind,
        String sourceName,
        String sourceUrl,
        boolean statisticalRate) {
}
