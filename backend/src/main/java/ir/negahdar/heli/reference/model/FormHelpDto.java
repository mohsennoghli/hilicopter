package ir.negahdar.heli.reference.model;

import java.time.LocalDateTime;

/** Form help text, as stored. */
public record FormHelpDto(
        String formCode,
        String title,
        String body,
        LocalDateTime updatedAt,
        String updatedBy) {
}
