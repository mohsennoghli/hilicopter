package ir.negahdar.heli.component.model;

import java.util.List;

public record AssemblyDto(
        Long id,
        String name,
        AssemblyType assemblyType,
        String position,
        String code,
        List<AssemblyDto> children) {
}
