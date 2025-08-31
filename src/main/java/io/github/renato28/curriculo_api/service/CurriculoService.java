package io.github.renato28.curriculo_api.service;

import io.github.renato28.curriculo_api.dtos.CurriculoDto;
import io.github.renato28.curriculo_api.exceptions.UsuarioNaoEncontradoException;
import io.github.renato28.curriculo_api.mapper.CurriculoMapper;
import io.github.renato28.curriculo_api.model.*;
import io.github.renato28.curriculo_api.repository.CurriculoRepository;
import io.github.renato28.curriculo_api.repository.TecnologiaRepository;
import io.github.renato28.curriculo_api.repository.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CurriculoService {

    private final CurriculoRepository curriculoRepository;
    private final UsuarioRepository usuarioRepository;
    private final CurriculoMapper curriculoMapper;

    @Transactional
    public CurriculoDto salvar(CurriculoDto dto, MultipartFile arquivo) throws IOException {
        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new UsuarioNaoEncontradoException("Usuário não encontrado"));
        Curriculo curriculo = curriculoMapper.toEntity(dto);
        curriculo.setUsuario(usuario);
        if (curriculo.getExperiencias() != null) {
            for (Experiencia experiencia : curriculo.getExperiencias()) {
                experiencia.setCurriculo(curriculo);
            }
        }

        if (curriculo.getFormacoes() != null) {
            for (Formacao formacao : curriculo.getFormacoes()) {
                formacao.setCurriculo(curriculo);
            }
        }

        if (curriculo.getIdiomas() != null) {
            for (Idioma idioma : curriculo.getIdiomas()) {
                idioma.setCurriculo(curriculo);
            }
        }

        Anexo anexo = new Anexo();
        anexo.setNomeArquivo(arquivo.getOriginalFilename());
        anexo.setTipoArquivo(arquivo.getContentType());
        anexo.setTamanho(arquivo.getSize());
        anexo.setDados(arquivo.getBytes());
        anexo.setCurriculo(curriculo);

        curriculo.setAnexo(anexo);

        Curriculo curriculoSalvo = curriculoRepository.save(curriculo);

        return curriculoMapper.toDto(curriculoSalvo);
    }

    public CurriculoDto buscarPorId(Long id) {
        Curriculo curriculo = curriculoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Curriculo não encontrado"));
        return curriculoMapper.toDto(curriculo);
    }

    public List<CurriculoDto> listarDto() {
        return curriculoMapper.toDtoList(curriculoRepository.findAll());
    }
}
