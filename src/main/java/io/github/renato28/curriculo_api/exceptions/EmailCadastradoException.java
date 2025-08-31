package io.github.renato28.curriculo_api.exceptions;

public class EmailCadastradoException extends RuntimeException {
    public EmailCadastradoException(String mensagem) {
        super(mensagem);
    }
}
