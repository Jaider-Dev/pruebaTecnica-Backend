package com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.mapper;

import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.TipoDane;
import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.dto.TipoDaneDTO;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface TipoDaneMapper {
    TipoDaneDTO toDto(TipoDane entity);
    TipoDane toEntity(TipoDaneDTO dto);
    void updateEntityFromDto(TipoDaneDTO dto, @MappingTarget TipoDane entity);
}
