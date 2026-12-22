CREATE TABLE usuarios
(
    id                       BIGSERIAL PRIMARY KEY,
    email                    VARCHAR(150) NOT NULL UNIQUE,
    senha_hash               VARCHAR(100) NOT NULL,
    ativo                    BOOLEAN      NOT NULL,
    tentativas_falhas_login  INTEGER      NOT NULL DEFAULT 0,
    bloqueado_ate            TIMESTAMP,
    cliente_id               BIGINT       NOT NULL UNIQUE,
    criado_em                TIMESTAMP    NOT NULL,

    CONSTRAINT fk_usuarios_cliente
        FOREIGN KEY (cliente_id) REFERENCES clientes (id),

    CONSTRAINT ck_usuarios_tentativas_falhas_login
        CHECK (tentativas_falhas_login >= 0)
);