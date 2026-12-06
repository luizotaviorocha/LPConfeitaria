CREATE DATABASE IF NOT EXISTS confeitaria_demanda_bd
  DEFAULT CHARACTER SET utf8mb4;

USE confeitaria_demanda_bd;

CREATE TABLE categoria (
  id INT NOT NULL AUTO_INCREMENT,
  nome VARCHAR(80) NOT NULL,
  descricao VARCHAR(200) NULL,
  margem_lucro DECIMAL(5,2) NULL,
  ativo TINYINT(1) NOT NULL DEFAULT 1,
  PRIMARY KEY (id),
  UNIQUE KEY uk_categoria_nome (nome)
) ENGINE = InnoDB;

CREATE TABLE ingrediente (
  id INT NOT NULL AUTO_INCREMENT,
  nome VARCHAR(100) NOT NULL,
  unidade VARCHAR(20) NOT NULL,
  quantidade INT NOT NULL DEFAULT 0,
  minimo DOUBLE NOT NULL,
  custo DOUBLE NOT NULL,
  validade DATE NOT NULL,
  ativo TINYINT(1) NOT NULL DEFAULT 1,
  PRIMARY KEY (id)
) ENGINE = InnoDB;

CREATE TABLE produto (
  id INT NOT NULL AUTO_INCREMENT,
  id_categoria INT NOT NULL,
  nome VARCHAR(120) NOT NULL,
  descricao TEXT NULL,
  preco DECIMAL(9,2) NOT NULL,
  tipo ENUM('ENCOMENDA', 'PRONTA') NOT NULL,
  estoque_pronto INT NULL,
  antecedencia_dias INT NULL,
  ativo TINYINT(1) NOT NULL DEFAULT 1,
  PRIMARY KEY (id),
  INDEX idx_produto_categoria (id_categoria),
  CONSTRAINT fk_produto_categoria
    FOREIGN KEY (id_categoria) REFERENCES categoria (id)
) ENGINE = InnoDB;

CREATE TABLE produto_ingrediente (
  id_produto INT NOT NULL,
  id_ingrediente INT NOT NULL,
  PRIMARY KEY (id_produto, id_ingrediente),
  INDEX idx_pi_ingrediente (id_ingrediente),
  CONSTRAINT fk_pi_produto
    FOREIGN KEY (id_produto) REFERENCES produto (id),
  CONSTRAINT fk_pi_ingrediente
    FOREIGN KEY (id_ingrediente) REFERENCES ingrediente (id)
) ENGINE = InnoDB;
