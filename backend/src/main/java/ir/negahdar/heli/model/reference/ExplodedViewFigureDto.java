package ir.negahdar.heli.model.reference;

/** Exploded-view figure index entry, as stored (see ExplodedViewFigure). */
public record ExplodedViewFigureDto(
        Long id,
        String figureNo,
        String title,
        String functionalGroup,
        String manualPage,
        String documentCode,
        String sourceDoc,
        String sourceType,
        String applicableTypes) {
}
