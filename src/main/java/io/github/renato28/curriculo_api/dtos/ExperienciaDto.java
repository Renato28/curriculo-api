package io.github.renato28.curriculo_api.dtos;

import lombok.Getter;
import lombok.Setter;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;

@Getter
@Setter
public class ExperienciaDto {
    private String empresa;
    private String cargo;
    private String descricao;
    private LocalDate inicio;
    private LocalDate fim;
    private Boolean atual;
    private Long curriculoId;
}
