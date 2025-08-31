package io.github.renato28.curriculo_api.service;

import io.github.renato28.curriculo_api.dtos.UsuarioDto;
import io.github.renato28.curriculo_api.exceptions.EmailCadastradoException;
import io.github.renato28.curriculo_api.mapper.UsuarioMapper;
import io.github.renato28.curriculo_api.model.Usuario;
import io.github.renato28.curriculo_api.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UsuarioDto cadastrar(UsuarioDto dto) {
        if (usuarioRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new EmailCadastradoException("Email já cadastrado.");
        }

        Usuario usuario = usuarioMapper.toEntity(dto);
        usuario.setSenha(passwordEncoder.encode(dto.getSenha()));
        usuario = usuarioRepository.save(usuario);
        return usuarioMapper.toDto(usuario);
    }
}
