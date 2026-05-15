package com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.dto;

import jakarta.validation.constraints.NotBlank;

public record DocenteDTO(
        Integer id,
        Integer idTipoDocumento,
        @NotBlank String numeroDocumento,
        @NotBlank String nombres,
        @NotBlank String apellidos,
        String fechaNacimiento,
        Integer asigDictadas,
        String gradoEscolaridad,
        Integer idGradoResponsable,
        String email,
        String fijo,
        String celular
) {}
