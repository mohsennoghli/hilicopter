package ir.negahdar.heli.model.defect;

import java.time.LocalDateTime;

public record DefectSymbolHistoryDto(
        Long id,
        Long defectId,
        SymbolEventType eventType,
        StatusSymbol fromSymbol,
        StatusSymbol toSymbol,
        String actorName,
        String actorRole,
        SymbolEventSource source,
        String reason,
        Long flightRecordId,
        Long sourceDefectId,
        LocalDateTime createdAt) {

    public static DefectSymbolHistoryDto from(DefectSymbolHistory h) {
        return new DefectSymbolHistoryDto(h.getId(), h.getDefect().getId(),
                h.getEventType(), h.getFromSymbol(), h.getToSymbol(),
                h.getActorName(), h.getActorRole(), h.getSource(),
                h.getReason(), h.getFlightRecordId(), h.getSourceDefectId(),
                h.getCreatedAt());
    }
}
