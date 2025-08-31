package io.github.renato28.curriculo_api.mapper;

import io.github.renato28.curriculo_api.dtos.IdiomaDto;
import io.github.renato28.curriculo_api.model.Idioma;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface IdiomaMapper {
    @Mapping(source = "nivel", target = "nivel")
    IdiomaDto toDto(Idioma idioma);
    @Mapping(source = "nivel", target = "nivel")
    Idioma toEntity(IdiomaDto dto);
}
