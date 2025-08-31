package io.github.renato28.curriculo_api.model;

import io.github.renato28.curriculo_api.model.enums.GrauFormacao;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "formacoes")
@Getter
@Setter
public class Formacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "curriculo_id")
    private Curriculo curriculo;

    private String instituicao;
    private String curso;

    @Enumerated(EnumType.STRING)
    private GrauFormacao grau;

    @Column(name = "inicio_ano")
    private Integer inicioAno;

    @Column(name = "conclusao_ano")
    private Integer conclusaoAno;
}
