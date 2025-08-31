CREATE TABLE ANEXOS(
    id SERIAL PRIMARY KEY,
    nome_arquivo VARCHAR(255) NOT NULL,
    tipo_arquivo VARCHAR(100) NOT NULL,
    tamanho BIGINT NOT NULL,
    dados BYTEA NOT NULL,
    curriculo_id BIGINT NOT NULL,
    data_upload TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_anexo_curriculo FOREIGN KEY (curriculo_id)
        REFERENCES curriculos(id) ON DELETE CASCADE
);