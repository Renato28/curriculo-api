package io.github.renato28.curriculo_api.dtos;

import io.github.renato28.curriculo_api.model.enums.TipoUsuario;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioDto {
    @NotBlank(message = "O campo Nome é obrigatório")
    private String nome;
    @NotBlank(message = "O campo Email é obrigatório")
    @Email
    private String email;

    @NotBlank
    private String senha;

    @NotNull
    private TipoUsuario tipo;
}
