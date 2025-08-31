package io.github.renato28.curriculo_api.mapper;

import io.github.renato28.curriculo_api.dtos.AnexoDto;
import io.github.renato28.curriculo_api.model.Anexo;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AnexoMapper {

    Anexo toEntity(AnexoDto dto);

    AnexoDto toDto(Anexo anexo);
}
