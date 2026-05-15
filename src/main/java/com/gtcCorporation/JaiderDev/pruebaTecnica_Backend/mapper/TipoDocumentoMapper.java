package com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.mapper;

import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.TipoDocumento;
import com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.model.dto.TipoDocumentoDTO;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface TipoDocumentoMapper {
    TipoDocumentoDTO toDto(TipoDocumento entity);
    TipoDocumento toEntity(TipoDocumentoDTO dto);
    void updateEntityFromDto(TipoDocumentoDTO dto, @MappingTarget TipoDocumento entity);
}
