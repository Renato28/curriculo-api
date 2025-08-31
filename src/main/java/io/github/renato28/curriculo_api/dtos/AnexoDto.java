package io.github.renato28.curriculo_api.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AnexoDto {

    private String nomeArquivo;
    private String tipoArquivo;
    private Long tamanho;
    private byte[] dados;
}
