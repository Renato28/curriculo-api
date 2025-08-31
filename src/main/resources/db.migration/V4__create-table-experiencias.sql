CREATE TABLE EXPERIENCIAS(
    id SERIAL PRIMARY KEY,
    curriculo_id INTEGER NOT NULL,
    empresa VARCHAR(150),
    cargo VARCHAR(100),
    descricao TEXT,
    inicio DATE,
    fim DATE,
    atual BOOLEAN DEFAULT FALSE,
    CONSTRAINT fk_curriculo_experiencia FOREIGN KEY (curriculo_id) REFERENCES curriculos(id) ON DELETE CASCADE
);