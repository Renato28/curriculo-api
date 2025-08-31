package io.github.renato28.curriculo_api.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "anexos")
@Getter
@Setter
public class Anexo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_arquivo", nullable = false)
    private String nomeArquivo;

    @Column(name = "tipo_arquivo", nullable = false)
    private String tipoArquivo;

    @Column(nullable = false)
    private Long tamanho;

    @Lob
    @Column(nullable = false)
    private byte[] dados;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "curriculo_id", nullable = false, unique = true)
    private Curriculo curriculo;

    @Column(name = "data_upload", nullable = false)
    private LocalDateTime dataUpload = LocalDateTime.now();
}
