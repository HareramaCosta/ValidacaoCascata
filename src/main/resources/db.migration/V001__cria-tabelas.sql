CREATE TABLE cliente (
  id bigint NOT NULL PRIMARY KEY auto_increment,
  nome VARCHAR(100) NOT NULL
);

CREATE TABLE telefone (
  id bigint NOT NULL PRIMARY KEY auto_increment,
  numero VARCHAR(20) NOT NULL,
  tipo VARCHAR(20) NOT NULL,
  cliente_id bigint NOT NULL
);

ALTER TABLE telefone ADD CONSTRAINT FK_TELEFONE_CLIENTE (cliente_id) REFERENCES cliente (id);