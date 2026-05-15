package com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.mapper;

import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.Estudiante;
import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.dto.EstudianteDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface EstudianteMapper {

    @Mapping(source = "tipoDocumento.id", target = "idTipoDocumento")
    @Mapping(source = "grado.id", target = "idGrado")
    @Mapping(source = "dane.id", target = "idDane")
    EstudianteDTO toDto(Estudiante entity);

    @Mapping(source = "idTipoDocumento", target = "tipoDocumento.id")
    @Mapping(source = "idGrado", target = "grado.id")
    @Mapping(source = "idDane", target = "dane.id")
    Estudiante toEntity(EstudianteDTO dto);

    @Mapping(source = "idTipoDocumento", target = "tipoDocumento.id")
    @Mapping(source = "idGrado", target = "grado.id")
    @Mapping(source = "idDane", target = "dane.id")
    void updateEntityFromDto(EstudianteDTO dto, @MappingTarget Estudiante entity);
}