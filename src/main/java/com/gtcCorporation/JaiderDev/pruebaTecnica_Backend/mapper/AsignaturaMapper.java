package com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.mapper;

import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.Asignatura;
import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.dto.AsignaturaDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface AsignaturaMapper {

    @Mapping(source = "docente.id", target = "idDocente")
    AsignaturaDTO toDto(Asignatura entity);

    @Mapping(source = "idDocente", target = "docente.id")
    Asignatura toEntity(AsignaturaDTO dto);

    @Mapping(source = "idDocente", target = "docente.id")
    void updateEntityFromDto(AsignaturaDTO dto, @MappingTarget Asignatura entity);
}
