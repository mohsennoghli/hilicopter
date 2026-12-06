package ir.negahdar.heli.defect.model;

import ir.negahdar.heli.common.StatusSymbol;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record SymbolAssignmentRequest(
        @NotNull StatusSymbol symbol,
        @NotBlank String tiPid,
        LocalDate date) {
}
