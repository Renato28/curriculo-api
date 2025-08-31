package io.github.renato28.curriculo_api.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginUsuarioDto {

    @NotBlank(message = "O campo Email é obrigatório")
    @Email(message = "Email inválido")
    private String email;

    @NotBlank(message = "O campo Senha é obrigatório")
    private String senha;
}
