package ir.negahdar.heli.model.component;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Assembly / sub-assembly registration and editing. A null
 * parentAssemblyId means a top-level (major) assembly of the asset.
 */
public record AssemblyRequest(
        @NotNull Long assetId,
        Long parentAssemblyId,
        @NotBlank @Size(max = 200) String name,
        AssemblyType assemblyType,
        @Size(max = 100) String position,
        @NotBlank @Size(max = 50) String code) {
}
