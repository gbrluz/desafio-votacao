CREATE TABLE pauta (
    id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    titulo     VARCHAR(200) NOT NULL,
    descricao  TEXT,
    criada_em  TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE sessao_votacao (
    id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    pauta_id   BIGINT NOT NULL REFERENCES pauta(id),
    aberta_em  TIMESTAMPTZ NOT NULL,
    fecha_em   TIMESTAMPTZ NOT NULL,
    CONSTRAINT uk_sessao_pauta UNIQUE (pauta_id)
);

CREATE TABLE voto (
    id            BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    pauta_id      BIGINT NOT NULL REFERENCES pauta(id),
    associado_id  VARCHAR(50) NOT NULL,
    opcao         VARCHAR(3) NOT NULL CHECK (opcao IN ('SIM', 'NAO')),
    criado_em     TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT uk_voto_pauta_associado UNIQUE (pauta_id, associado_id)
);
