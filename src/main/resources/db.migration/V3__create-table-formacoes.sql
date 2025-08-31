CREATE TYPE grau_formacao AS ENUM ('TÉCNICO', 'GRADUACAO', 'POS_GRADUACAO', 'MESTRADO', 'DOUTORADO')

CREATE TABLE FORMACOES(
    id SERIAL PRIMARY KEY,
    curriculo_id INTEGER NOT NULL,
    instituicao VARCHAR(150),
    curso VARCHAR(150),
    grau grau_formacao NOT NULL,
    inicio_ano INTEGER,
    conclusao_ano INTEGER,
    CONSTRAINT fk_curriculo_formacao FOREIGN KEY (curriculo_id) REFERENCES curriculos(id) ON DELETE CASCADE
);