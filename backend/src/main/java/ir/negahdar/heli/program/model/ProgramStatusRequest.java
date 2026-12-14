package ir.negahdar.heli.program.model;

/** New status for PATCH /api/programs/{id}/status. Kept as a plain string
 *  so an unknown value fails in the service with a clear error instead
 *  of a bare deserialization 400. */
public record ProgramStatusRequest(String status) {
}
