package ir.negahdar.heli.model.defect;

import jakarta.validation.constraints.NotNull;

/** Body of POST /api/form-13: open a new -13 record for one aircraft. */
public record Form13Request(
        @NotNull Long assetId,
        String remarks) {
}
