package com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.mapper;

import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.Docente;
import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.dto.DocenteDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface DocenteMapper {

    @Mapping(source = "tipoDocumento.id", target = "idTipoDocumento")
    @Mapping(source = "gradoResponsable.id", target = "idGradoResponsable")
    DocenteDTO toDto(Docente entity);

    @Mapping(source = "idTipoDocumento", target = "tipoDocumento.id")
    @Mapping(source = "idGradoResponsable", target = "gradoResponsable.id")
    Docente toEntity(DocenteDTO dto);

    @Mapping(source = "idTipoDocumento", target = "tipoDocumento.id")
    @Mapping(source = "idGradoResponsable", target = "gradoResponsable.id")
    void updateEntityFromDto(DocenteDTO dto, @MappingTarget Docente entity);
}
