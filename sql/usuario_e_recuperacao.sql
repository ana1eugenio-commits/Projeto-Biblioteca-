-- Execute no banco da biblioteca
USE `bliblioteca_infog_sofiaeana`;

-- Tabela de usuários (senha guardada SOMENTE como hash BCrypt)
CREATE TABLE IF NOT EXISTS usuario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nomeusuario VARCHAR(255) NOT NULL UNIQUE,
    senhahash VARCHAR(60) NOT NULL,
    email VARCHAR(255)
);

-- Tabela de tokens de recuperação de senha
-- token     : código aleatório enviado no link do e-mail
-- expiracao : data/hora limite para uso do token
-- usado     : 0 = ainda válido, 1 = já utilizado (não pode ser reutilizado)
CREATE TABLE IF NOT EXISTS token_recuperacao (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario_id INT NOT NULL,
    token VARCHAR(100) NOT NULL UNIQUE,
    expiracao DATETIME NOT NULL,
    usado TINYINT(1) NOT NULL DEFAULT 0,
    CONSTRAINT fk_token_usuario FOREIGN KEY (usuario_id) REFERENCES usuario(id) ON DELETE CASCADE
);

-- SE O CADASTRO DER ERRO "Unknown column": a tabela usuario antiga tem outras colunas.
-- Descomente e rode as 3 linhas abaixo para recriar do jeito certo (apaga usuários antigos):
-- DROP TABLE IF EXISTS token_recuperacao;
-- DROP TABLE IF EXISTS usuario;
-- (depois rode este arquivo inteiro de novo)
