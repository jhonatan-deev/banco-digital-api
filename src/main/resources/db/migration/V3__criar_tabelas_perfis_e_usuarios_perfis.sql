CREATE TABLE perfis
(
    id        BIGSERIAL PRIMARY KEY,
    nome      VARCHAR(50) NOT NULL UNIQUE,
    criado_em TIMESTAMP   NOT NULL,

    CONSTRAINT ck_perfis_nome
        CHECK (nome IN ('ROLE_CLIENTE', 'ROLE_ADMIN', 'ROLE_GERENTE'))
);

CREATE TABLE usuarios_perfis
(
    usuario_id BIGINT NOT NULL,
    perfil_id  BIGINT NOT NULL,

    PRIMARY KEY (usuario_id, perfil_id),

    CONSTRAINT fk_usuarios_perfis_usuario
        FOREIGN KEY (usuario_id) REFERENCES usuarios (id),

    CONSTRAINT fk_usuarios_perfis_perfil
        FOREIGN KEY (perfil_id) REFERENCES perfis (id)
);

INSERT INTO perfis (nome, criado_em)
VALUES ('ROLE_CLIENTE', CURRENT_TIMESTAMP),
       ('ROLE_ADMIN', CURRENT_TIMESTAMP),
       ('ROLE_GERENTE', CURRENT_TIMESTAMP);
