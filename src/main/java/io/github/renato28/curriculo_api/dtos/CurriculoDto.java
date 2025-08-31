package io.github.renato28.curriculo_api.dtos;

import io.github.renato28.curriculo_api.model.Tecnologia;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class CurriculoDto {
    @NotBlank(message = "O campo Resumo é obrigatório")
    private String resumo;
    @NotBlank(message = "O campo Linkedin é obrigatório")
    private String linkedin;
    @NotBlank(message = "O campo Github é obrigatório")
    private String github;
    @NotBlank(message = "O campo Portfolio é obrigatório")
    private String portfolio;

    private AnexoDto anexo;

    @NotNull
    private List<TecnologiaDto> tecnologias;
    @NotNull
    private List<FormacaoDto> formacoes;
    @NotNull
    private List<ExperienciaDto> experiencias;
    @NotNull
    private List<IdiomaDto> idiomas;

    private Long usuarioId;

    private LocalDateTime dataAtualizacao;
}
