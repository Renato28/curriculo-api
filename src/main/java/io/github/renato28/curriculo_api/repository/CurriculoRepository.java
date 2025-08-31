package io.github.renato28.curriculo_api.repository;

import io.github.renato28.curriculo_api.model.Curriculo;
import io.github.renato28.curriculo_api.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CurriculoRepository extends JpaRepository<Curriculo, Long> {

    Optional<Curriculo> findByUsuario(Usuario usuario);
}
