package com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.mapper;

import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.Dane;
import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.dto.DaneDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface DaneMapper {
    @Mapping(source = "tipoDane.id", target = "idTipoDane")
    DaneDTO toDto(Dane entity);

    @Mapping(source = "idTipoDane", target = "tipoDane.id")
    Dane toEntity(DaneDTO dto);

    @Mapping(source = "idTipoDane", target = "tipoDane.id")
    void updateEntityFromDto(DaneDTO dto, @MappingTarget Dane entity);
}
