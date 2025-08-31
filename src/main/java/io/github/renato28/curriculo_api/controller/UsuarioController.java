package io.github.renato28.curriculo_api.controller;

import io.github.renato28.curriculo_api.dtos.UsuarioDto;
import io.github.renato28.curriculo_api.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<UsuarioDto> cadastrar(@RequestBody @Valid UsuarioDto dto){
        UsuarioDto criado = usuarioService.cadastrar(dto);
        return ResponseEntity.ok(criado);
    }
}
