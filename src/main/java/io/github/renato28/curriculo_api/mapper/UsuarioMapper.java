package io.github.renato28.curriculo_api.mapper;

import io.github.renato28.curriculo_api.dtos.UsuarioDto;
import io.github.renato28.curriculo_api.model.Usuario;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {
    Usuario toEntity(UsuarioDto dto);
    UsuarioDto toDto(Usuario usuario);
}
