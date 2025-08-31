CREATE TABLE CURRICULO_TECNOLOGIAS(
    curriculo_id INT NOT NULL,
    tecnologia_id INT NOT NULL,
    PRIMARY KEY (curriculo_id, tecnologia_id),
    CONSTRAINT fk_curriculo_tecnologia_curriculo FOREIGN KEY (curriculo_id) REFERENCES curriculos(id) ON DELETE CASCADE,
    CONSTRAINT fk_curriculo_tecnologia_tecnologia FOREIGN KEY (tecnologia_id) REFERENCES tecnologias(id) ON DELETE CASCADE
);