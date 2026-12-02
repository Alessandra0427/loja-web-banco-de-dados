-- Banco de dados da Loja Web - PostgreSQL
CREATE DATABASE loja_web;
\connect loja_web;

CREATE TABLE IF NOT EXISTS produtos (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    descricao VARCHAR(500),
    preco NUMERIC(10,2) NOT NULL CHECK (preco >= 0)
);

INSERT INTO produtos (nome, descricao, preco)
SELECT dados.nome, dados.descricao, dados.preco
FROM (VALUES
 ('Notebook', 'Notebook para trabalho e estudos.', 3500.00),
 ('Mouse', 'Mouse óptico USB.', 80.00),
 ('Teclado Mecânico', 'Teclado mecânico para produtividade.', 250.00),
 ('Monitor', 'Monitor para estação de trabalho.', 1200.00),
 ('Headset', 'Headset para aulas e reuniões.', 180.00)
) AS dados(nome, descricao, preco)
WHERE NOT EXISTS (SELECT 1 FROM produtos);
