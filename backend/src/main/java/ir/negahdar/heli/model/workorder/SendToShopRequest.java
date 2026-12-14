package ir.negahdar.heli.model.workorder;

import jakarta.validation.constraints.NotBlank;

public record SendToShopRequest(
        @NotBlank String shop) {
}
