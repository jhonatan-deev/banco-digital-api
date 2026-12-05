CREATE TABLE clientes
(
    id              BIGSERIAL PRIMARY KEY,
    nome_completo   VARCHAR(150) NOT NULL,
    cpf             VARCHAR(11)  NOT NULL UNIQUE,
    email           VARCHAR(150) NOT NULL UNIQUE,
    telefone        VARCHAR(11)  NOT NULL,
    data_nascimento DATE         NOT NULL,
    ativo           BOOLEAN      NOT NULL,
    criado_em       TIMESTAMP    NOT NULL
);