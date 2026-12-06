package ir.negahdar.heli.program.model;

/** Result of applying a template row to an aircraft: idempotent counts. */
public record TemplateApplyResult(int created, int skipped) {
}
