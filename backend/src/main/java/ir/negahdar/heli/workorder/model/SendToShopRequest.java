package ir.negahdar.heli.workorder.model;

import jakarta.validation.constraints.NotBlank;

public record SendToShopRequest(
        @NotBlank String shop) {
}
