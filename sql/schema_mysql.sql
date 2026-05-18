CREATE DATABASE IF NOT EXISTS estoque_veiculos;
USE estoque_veiculos;

CREATE TABLE IF NOT EXISTS marcas (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(80) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS modelos (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    marca_id BIGINT NOT NULL,
    CONSTRAINT fk_modelo_marca FOREIGN KEY (marca_id) REFERENCES marcas(id)
);

CREATE TABLE IF NOT EXISTS veiculos (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    marca_id BIGINT NOT NULL,
    modelo_id BIGINT NOT NULL,
    ano_fabricacao INT NOT NULL,
    cor VARCHAR(40) NOT NULL,
    preco DECIMAL(12,2) NOT NULL,
    quilometragem INT NOT NULL,
    status VARCHAR(20) NOT NULL,
    CONSTRAINT fk_veiculo_marca FOREIGN KEY (marca_id) REFERENCES marcas(id),
    CONSTRAINT fk_veiculo_modelo FOREIGN KEY (modelo_id) REFERENCES modelos(id)
);

INSERT INTO marcas (nome) VALUES ('Toyota'), ('Honda');
INSERT INTO modelos (nome, marca_id) VALUES ('Corolla', 1), ('Civic', 2);
INSERT INTO veiculos (marca_id, modelo_id, ano_fabricacao, cor, preco, quilometragem, status)
VALUES
    (1, 1, 2022, 'Prata', 128900.00, 32000, 'DISPONIVEL'),
    (2, 2, 2021, 'Preto', 119500.00, 41000, 'RESERVADO');
