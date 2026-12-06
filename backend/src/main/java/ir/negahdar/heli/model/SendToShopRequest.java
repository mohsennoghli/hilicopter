package ir.negahdar.heli.model;

import jakarta.validation.constraints.NotBlank;

public record SendToShopRequest(
        @NotBlank String shop) {
}
