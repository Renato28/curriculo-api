package io.github.renato28.curriculo_api.dtos;

import io.github.renato28.curriculo_api.model.Idioma;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IdiomaDto {
    private String idioma;
    private String nivel;
    private Long curriculoId;
}
