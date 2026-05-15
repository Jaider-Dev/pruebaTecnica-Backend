package com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EstudianteDTO(
        Integer id,
        @NotNull Integer idTipoDocumento,
        @NotBlank String numeroDocumento,
        @NotBlank String nombre,
        @NotBlank String apellidos,
        String fechaNacimiento,
        @NotNull Integer idGrado,
        @NotNull Integer idDane,
        String direccion,
        String email,
        String fijo,
        String celular
) {}
