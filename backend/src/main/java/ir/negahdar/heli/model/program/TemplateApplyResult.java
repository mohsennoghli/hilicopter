package ir.negahdar.heli.model.program;

/** Result of applying a template row to an aircraft: idempotent counts. */
public record TemplateApplyResult(int created, int skipped) {
}
