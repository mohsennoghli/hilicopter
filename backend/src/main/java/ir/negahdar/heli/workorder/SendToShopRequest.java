package ir.negahdar.heli.workorder;

import jakarta.validation.constraints.NotBlank;

public record SendToShopRequest(
        @NotBlank String shop) {
}
