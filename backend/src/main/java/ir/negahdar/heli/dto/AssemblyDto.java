package ir.negahdar.heli.dto;

import ir.negahdar.heli.model.AssemblyType;

import java.util.List;

public record AssemblyDto(
        Long id,
        String name,
        AssemblyType assemblyType,
        String position,
        String code,
        List<AssemblyDto> children) {
}
