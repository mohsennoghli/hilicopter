package ir.negahdar.heli.asset.model;

/** One failed row of an Excel unit-item import: the Excel row number and why it was skipped. */
public record UnitItemImportError(int rowNumber, String reason) {
}
