package io.github.renato28.curriculo_api.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FormacaoDto {
    private String instituicao;
    private String curso;
    private String grau;
    private Integer inicioAno;
    private Integer conclusaoAno;
    private Long curriculoId;
}
