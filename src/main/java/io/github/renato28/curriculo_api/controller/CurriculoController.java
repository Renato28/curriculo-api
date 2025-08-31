package io.github.renato28.curriculo_api.controller;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import io.github.renato28.curriculo_api.dtos.CurriculoDto;
import io.github.renato28.curriculo_api.service.CurriculoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/curriculos")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class CurriculoController {

    private final CurriculoService curriculoService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> salvar(
            @RequestPart("curriculo") CurriculoDto dto,
            @RequestPart(value = "arquivo", required = false) MultipartFile arquivo
    ) throws IOException {
        CurriculoDto salvo = curriculoService.salvar(dto, arquivo);
        return ResponseEntity.ok(salvo);
    }


    @GetMapping("/{id}")
    public ResponseEntity<CurriculoDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(curriculoService.buscarPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<CurriculoDto>> listarTodos() {
        return ResponseEntity.ok(curriculoService.listarDto());
    }
}
