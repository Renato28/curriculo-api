package io.github.renato28.curriculo_api.mapper;

import io.github.renato28.curriculo_api.dtos.FormacaoDto;
import io.github.renato28.curriculo_api.model.Formacao;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FormacaoMapper {
    FormacaoDto toDto(Formacao formacao);
    Formacao toEntity(FormacaoDto formacaoDto);
}
