package io.github.renato28.curriculo_api.model;

import io.github.renato28.curriculo_api.model.enums.NivelIdioma;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "idiomas")
@Getter
@Setter
public class Idioma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "curriculo_id")
    private Curriculo curriculo;

    private String idioma;

    @Enumerated(EnumType.STRING)
    private NivelIdioma nivel;
}
