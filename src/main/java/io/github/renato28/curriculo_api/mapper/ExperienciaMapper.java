package io.github.renato28.curriculo_api.mapper;

import io.github.renato28.curriculo_api.dtos.ExperienciaDto;
import io.github.renato28.curriculo_api.model.Experiencia;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ExperienciaMapper {
    ExperienciaDto toDto(Experiencia experiencia);
    Experiencia toEntity(ExperienciaDto dto);
}
