package ir.negahdar.heli.model.asset;

import java.util.List;

/**
 * Result of an Excel unit-item import: how many data rows were read, how
 * many were created, and one entry per failed row (row number + reason).
 * A failed row never fails the whole import.
 */
public record UnitItemImportResult(int totalRows, int importedCount, List<UnitItemImportError> errors) {
}
