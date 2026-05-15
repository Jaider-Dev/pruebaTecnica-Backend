package com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.dto;

import jakarta.validation.constraints.NotBlank;

public record AsignaturaDTO(
        Integer id,
        @NotBlank String descripcion,
        Integer idDocente
) {}
