package ir.negahdar.heli.model.component;

import java.util.List;

public record AssemblyDto(
        Long id,
        String name,
        AssemblyType assemblyType,
        String position,
        String code,
        List<AssemblyDto> children) {
}
