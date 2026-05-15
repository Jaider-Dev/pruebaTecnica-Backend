package com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.mapper;

import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.Grado;
import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.dto.GradoDTO;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface GradoMapper {
    GradoDTO toDto(Grado entity);
    Grado toEntity(GradoDTO dto);
    void updateEntityFromDto(GradoDTO dto, @MappingTarget Grado entity);
}
