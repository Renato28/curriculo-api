package io.github.renato28.curriculo_api.mapper;

import io.github.renato28.curriculo_api.dtos.TecnologiaDto;
import io.github.renato28.curriculo_api.model.Tecnologia;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TecnologiaMapper {

    TecnologiaDto toDto(Tecnologia tecnologia);

    Tecnologia toEntity(TecnologiaDto dto);
}
