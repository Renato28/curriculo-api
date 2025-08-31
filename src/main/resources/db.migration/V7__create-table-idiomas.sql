CREATE TYPE nivel_idioma AS ENUM ('BÁSICO', 'INTERMEDIÁRIO', 'AVANÇADO', 'FLUENTE')

CREATE TABLE IDIOMAS(
    id SERIAL PRIMARY KEY,
    curriculo_id INTEGER NOT NULL,
    idioma VARCHAR(100),
    nivel nivel_idioma NOT NULL

    CONSTRAINT fk_idioma_curriculo FOREIGN KEY (curriculo_id) REFERENCES curriculos(id) ON DELETE CASCADE
);