package ir.negahdar.heli.model.asset;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Edit of an existing helicopter's identity data: name, serial number,
 * registration, home base (location) and status. The code and type are
 * the asset's identity and stay fixed (assemblies, engines and programs
 * hang off them), and the flown totals are only changed by flight
 * records (EndDay), never by hand here.
 */
public record AssetUpdateRequest(
        @NotBlank @Size(max = 200) String name,
        @NotBlank @Size(max = 100) String serialNumber,
        @Size(max = 20) String registration,
        @Size(max = 100) String location,
        AssetStatus status) {
}
