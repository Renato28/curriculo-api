package io.github.renato28.curriculo_api.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "experiencias")
@Getter
@Setter
public class Experiencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "curriculo_id")
    private Curriculo curriculo;

    private String empresa;
    private String cargo;

    @Column(columnDefinition = "TEXT")
    private String descricao;

    private LocalDate inicio;
    private LocalDate fim;
    private Boolean atual = false;
}
