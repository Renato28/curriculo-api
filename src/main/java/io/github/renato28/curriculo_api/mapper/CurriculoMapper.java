package io.github.renato28.curriculo_api.mapper;

import io.github.renato28.curriculo_api.dtos.CurriculoDto;
import io.github.renato28.curriculo_api.model.Curriculo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring",
        uses = {TecnologiaMapper.class,
                FormacaoMapper.class,
                ExperienciaMapper.class,
                IdiomaMapper.class,
                AnexoMapper.class})
public interface CurriculoMapper {

    CurriculoDto toDto(Curriculo entity);

    Curriculo toEntity(CurriculoDto dto);

    List<CurriculoDto> toDtoList(List<Curriculo> list);
}
