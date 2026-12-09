bliblioteca_infog_sofiaeanaautor-- --------------------------------------------------------
-- Servidor:                     127.0.0.1
-- Versão do servidor:           8.0.42 - MySQL Community Server - GPL
-- OS do Servidor:               Win64
-- HeidiSQL Versão:              12.10.0.7000
-- --------------------------------------------------------

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET NAMES utf8 */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;


-- Copiando estrutura do banco de dados para bliblioteca_infog_sofiaeana
DROP DATABASE IF EXISTS `bliblioteca_infog_sofiaeana`;
CREATE DATABASE IF NOT EXISTS `bliblioteca_infog_sofiaeana` /*!40100 DEFAULT CHARACTER SET utf8mb3 */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `bliblioteca_infog_sofiaeana`;

-- Copiando estrutura para tabela bliblioteca_infog_sofiaeana.autor
DROP TABLE IF EXISTS `autor`;
CREATE TABLE IF NOT EXISTS `autor` (
  `codAutor` int NOT NULL AUTO_INCREMENT,
  `nomeAutor` varchar(500) NOT NULL,
  `dataNascimento` date NOT NULL,
  `nacionalidade` varchar(100) NOT NULL DEFAULT '',
  `dataFalecimento` date DEFAULT (0),
  PRIMARY KEY (`codAutor`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb3;

-- Copiando dados para a tabela bliblioteca_infog_sofiaeana.autor: ~11 rows (aproximadamente)
DELETE FROM `autor`;
INSERT INTO `autor` (`codAutor`, `nomeAutor`, `dataNascimento`, `nacionalidade`, `dataFalecimento`) VALUES
	(1, 'Jane Austen', '2000-11-02', 'FGJ', '0000-00-00'),
	(2, 'Stephen King', '2021-05-22', 'CFHJKGCH', '0000-00-00'),
	(3, 'J. R. R. Tolkien', '2000-02-22', 'GHKJCGHK', '0000-00-00'),
	(4, 'Frank Herbert', '2001-03-21', 'HGKCG', '0000-00-00'),
	(5, 'Machado de Assis', '2003-03-23', 'GCHKCGH', '0000-00-00'),
	(7, 'aaa', '2026-06-09', 'hgkm', '2026-06-30'),
	(8, 'aaa', '2026-06-09', 'hgkm', '2026-06-30'),
	(9, 'Machado de Assis', '1839-06-21', 'Brasileira', '1908-09-29'),
	(10, 'Machado de Assis', '1839-06-21', 'Brasileira', '1908-09-29'),
	(11, 'aaa', '2026-06-09', 'hgkm', '2026-06-30'),
	(12, 'aaa', '2026-06-09', 'hgkm', '2026-06-30');

-- Copiando estrutura para tabela bliblioteca_infog_sofiaeana.categoria
DROP TABLE IF EXISTS `categoria`;
CREATE TABLE IF NOT EXISTS `categoria` (
  `codCategoria` int NOT NULL AUTO_INCREMENT,
  `nomeCategoria` varchar(500) NOT NULL,
  PRIMARY KEY (`codCategoria`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb3;

-- Copiando dados para a tabela bliblioteca_infog_sofiaeana.categoria: ~6 rows (aproximadamente)
DELETE FROM `categoria`;
INSERT INTO `categoria` (`codCategoria`, `nomeCategoria`) VALUES
	(1, 'Romances'),
	(2, 'Terror'),
	(3, 'Fantasia'),
	(4, 'Biografia e Autobiografia'),
	(5, 'poesia'),
	(7, 'dfg');

-- Copiando estrutura para tabela bliblioteca_infog_sofiaeana.cliente
DROP TABLE IF EXISTS `cliente`;
CREATE TABLE IF NOT EXISTS `cliente` (
  `codCliente` int NOT NULL AUTO_INCREMENT,
  `nomeCliente` varchar(500) NOT NULL,
  `cpf` varchar(45) NOT NULL,
  `email` varchar(45) NOT NULL,
  `telefone` varchar(50) NOT NULL,
  `endereco` varchar(50) NOT NULL,
  `cidade` varchar(50) NOT NULL,
  `estado` varchar(50) NOT NULL,
  PRIMARY KEY (`codCliente`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb3;

-- Copiando dados para a tabela bliblioteca_infog_sofiaeana.cliente: ~5 rows (aproximadamente)
DELETE FROM `cliente`;
INSERT INTO `cliente` (`codCliente`, `nomeCliente`, `cpf`, `email`, `telefone`, `endereco`, `cidade`, `estado`) VALUES
	(1, 'Maria da Silva', '12345678956', '1', '', '', '', ''),
	(2, 'João de Souza', '78945612332', '1', '', '', '', ''),
	(3, 'Cláudia Siqueiraa', '98765432156', '1', '', '', '', ''),
	(5, 'manoel', '123', '1@32', '', '', '', ''),
	(6, 'fghjk', 'vchkmgh', 'chjjfx@Dsg', 'jhgjkmh', 'hjmcfghjkm', 'ghkmcgh', 'cghjk');

-- Copiando estrutura para tabela bliblioteca_infog_sofiaeana.doacoes
DROP TABLE IF EXISTS `doacoes`;
CREATE TABLE IF NOT EXISTS `doacoes` (
  `codDoacao` int NOT NULL AUTO_INCREMENT,
  `codCliente` int NOT NULL,
  `data_doacao` date NOT NULL,
  `descricao` text,
  PRIMARY KEY (`codDoacao`),
  KEY `codCliente` (`codCliente`),
  CONSTRAINT `doacoes_ibfk_1` FOREIGN KEY (`codCliente`) REFERENCES `cliente` (`codCliente`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb3;

-- Copiando dados para a tabela bliblioteca_infog_sofiaeana.doacoes: ~3 rows (aproximadamente)
DELETE FROM `doacoes`;
INSERT INTO `doacoes` (`codDoacao`, `codCliente`, `data_doacao`, `descricao`) VALUES
	(1, 1, '2026-07-14', 'ijhÃ³ij'),
	(2, 5, '2026-07-08', ''),
	(3, 1, '2026-07-01', '');

-- Copiando estrutura para tabela bliblioteca_infog_sofiaeana.emprestimo
DROP TABLE IF EXISTS `emprestimo`;
CREATE TABLE IF NOT EXISTS `emprestimo` (
  `codEmprestimo` int NOT NULL AUTO_INCREMENT,
  `dataEmprestimo` date NOT NULL,
  `dataPrevistaDevolucao` date NOT NULL,
  `dataDevolucao` date DEFAULT NULL,
  `multa` decimal(20,6) NOT NULL DEFAULT (0),
  `status` char(50) DEFAULT NULL,
  `livro_codLivro` int NOT NULL,
  `cliente_codCliente` int NOT NULL,
  PRIMARY KEY (`codEmprestimo`,`livro_codLivro`,`cliente_codCliente`) USING BTREE,
  KEY `fk_emprestimo_livro1_idx` (`livro_codLivro`),
  KEY `fk_emprestimo_cliente` (`cliente_codCliente`),
  CONSTRAINT `fk_cliente` FOREIGN KEY (`cliente_codCliente`) REFERENCES `cliente` (`codCliente`),
  CONSTRAINT `fk_emprestimo_livro1` FOREIGN KEY (`livro_codLivro`) REFERENCES `livro` (`codLivro`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb3;

-- Copiando dados para a tabela bliblioteca_infog_sofiaeana.emprestimo: ~3 rows (aproximadamente)
DELETE FROM `emprestimo`;
INSERT INTO `emprestimo` (`codEmprestimo`, `dataEmprestimo`, `dataPrevistaDevolucao`, `dataDevolucao`, `multa`, `status`, `livro_codLivro`, `cliente_codCliente`) VALUES
	(6, '2026-07-14', '2026-07-06', '2026-07-07', 0.000000, 'emprestado', 1, 2),
	(7, '2026-06-30', '2026-07-15', '2026-07-29', 0.000000, 'atrasado', 6, 1),
	(8, '2026-07-07', '2026-07-05', '2026-07-07', 0.000000, 'emprestado', 2, 1);

-- Copiando estrutura para tabela bliblioteca_infog_sofiaeana.evento
DROP TABLE IF EXISTS `evento`;
CREATE TABLE IF NOT EXISTS `evento` (
  `codEvento` int NOT NULL AUTO_INCREMENT,
  `nomeEvento` varchar(500) NOT NULL,
  `descricao` varchar(500) NOT NULL,
  `dataEvento` date NOT NULL DEFAULT (0),
  `horaEvento` time NOT NULL DEFAULT (0),
  `capacidade` int NOT NULL DEFAULT (0),
  PRIMARY KEY (`codEvento`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb3;

-- Copiando dados para a tabela bliblioteca_infog_sofiaeana.evento: ~2 rows (aproximadamente)
DELETE FROM `evento`;
INSERT INTO `evento` (`codEvento`, `nomeEvento`, `descricao`, `dataEvento`, `horaEvento`, `capacidade`) VALUES
	(1, 'Natal', '', '2025-12-24', '00:00:00', 0),
	(3, 'fghjk', 'gfhmghnkm', '2026-06-03', '16:31:00', 4);

-- Copiando estrutura para tabela bliblioteca_infog_sofiaeana.fornecedor
DROP TABLE IF EXISTS `fornecedor`;
CREATE TABLE IF NOT EXISTS `fornecedor` (
  `codFornecedor` int NOT NULL AUTO_INCREMENT,
  `nomeFornecedor` varchar(500) NOT NULL,
  `cnpj` varchar(500) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT NULL,
  `cpf` varchar(50) DEFAULT NULL,
  `email` varchar(50) NOT NULL,
  `telefone` varchar(50) NOT NULL,
  `endereco` varchar(50) NOT NULL,
  `cidade` varchar(50) NOT NULL,
  `estado` varchar(50) NOT NULL,
  PRIMARY KEY (`codFornecedor`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb3;

-- Copiando dados para a tabela bliblioteca_infog_sofiaeana.fornecedor: ~3 rows (aproximadamente)
DELETE FROM `fornecedor`;
INSERT INTO `fornecedor` (`codFornecedor`, `nomeFornecedor`, `cnpj`, `cpf`, `email`, `telefone`, `endereco`, `cidade`, `estado`) VALUES
	(5, 'via', '123', NULL, '', '', '', '', ''),
	(6, 'bg', '234', NULL, '', '', '', '', ''),
	(7, 'hyrtikvjl', 'j.Ã§lvhj', 'kÃ§hvjkÃ§lvn', 'fyhk@vbjk', 'vhjkÃ§.;bjkln', 'bjkÃ§~jbg', 'kÃ§~vjkÃ§', 'jÃ§kvjkÃ§');

-- Copiando estrutura para tabela bliblioteca_infog_sofiaeana.funcionario
DROP TABLE IF EXISTS `funcionario`;
CREATE TABLE IF NOT EXISTS `funcionario` (
  `codFuncionario` int NOT NULL AUTO_INCREMENT,
  `nomeFuncionario` varchar(45) NOT NULL,
  `cpf` varchar(45) NOT NULL,
  `dataNacimento` date NOT NULL,
  `email` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL,
  `telefone` varchar(45) NOT NULL,
  `cargo` varchar(45) NOT NULL,
  `dataContratacao` date NOT NULL DEFAULT (0),
  `salario` decimal(20,6) DEFAULT NULL,
  PRIMARY KEY (`codFuncionario`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb3;

-- Copiando dados para a tabela bliblioteca_infog_sofiaeana.funcionario: ~5 rows (aproximadamente)
DELETE FROM `funcionario`;
INSERT INTO `funcionario` (`codFuncionario`, `nomeFuncionario`, `cpf`, `dataNacimento`, `email`, `telefone`, `cargo`, `dataContratacao`, `salario`) VALUES
	(1, 'Maurício de Sousa', '1234568998', '0000-00-00', '1', '', 'Supervisor', '2005-11-30', NULL),
	(3, 'ukjh', 'kmjcghvmk', '2026-06-09', 'fcgjzdg@jfgdj', 'fdkdfgh', 'cvhkfghk', '2026-06-02', 54988.000000),
	(4, 'Maria Silva', '12345678900', '1990-01-15', 'maria@teste.com', '35999990000', 'Bibliotecária', '2024-01-10', 2500.000000),
	(5, 'Maria Silva', '12345678900', '1990-01-15', 'maria@teste.com', '35999990000', 'Bibliotecária', '2024-01-10', 2500.000000),
	(6, 'ukjh', 'kmjcghvmk', '2026-06-09', 'fcgjzdg@jfgdj', 'fdkdfgh', 'cvhkfghk', '2026-06-02', 0.000000);

-- Copiando estrutura para tabela bliblioteca_infog_sofiaeana.itensdoacoes
DROP TABLE IF EXISTS `itensdoacoes`;
CREATE TABLE IF NOT EXISTS `itensdoacoes` (
  `codDoacao` int NOT NULL,
  `codLivro` int NOT NULL,
  `quantidade` int DEFAULT '1',
  KEY `codDoacao` (`codDoacao`),
  KEY `codLivro` (`codLivro`),
  CONSTRAINT `itensdoacoes_ibfk_1` FOREIGN KEY (`codDoacao`) REFERENCES `doacoes` (`codDoacao`),
  CONSTRAINT `itensdoacoes_ibfk_2` FOREIGN KEY (`codLivro`) REFERENCES `livro` (`codLivro`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;

-- Copiando dados para a tabela bliblioteca_infog_sofiaeana.itensdoacoes: ~0 rows (aproximadamente)
DELETE FROM `itensdoacoes`;

-- Copiando estrutura para tabela bliblioteca_infog_sofiaeana.itensemprestimo
DROP TABLE IF EXISTS `itensemprestimo`;
CREATE TABLE IF NOT EXISTS `itensemprestimo` (
  `codEmprestimo` int NOT NULL,
  `codLivro` int NOT NULL,
  `data_prevista_devolucao` date NOT NULL,
  `data_devolucao` date DEFAULT NULL,
  `status` enum('emprestado','devolvido','atrasado') DEFAULT 'emprestado',
  KEY `codEmprestimo` (`codEmprestimo`),
  KEY `codLivro` (`codLivro`),
  CONSTRAINT `itensemprestimo_ibfk_1` FOREIGN KEY (`codEmprestimo`) REFERENCES `emprestimo` (`codEmprestimo`),
  CONSTRAINT `itensemprestimo_ibfk_2` FOREIGN KEY (`codLivro`) REFERENCES `livro` (`codLivro`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;

-- Copiando dados para a tabela bliblioteca_infog_sofiaeana.itensemprestimo: ~0 rows (aproximadamente)
DELETE FROM `itensemprestimo`;

-- Copiando estrutura para tabela bliblioteca_infog_sofiaeana.livro
DROP TABLE IF EXISTS `livro`;
CREATE TABLE IF NOT EXISTS `livro` (
  `codLivro` int NOT NULL AUTO_INCREMENT,
  `nomeLivro` varchar(500) NOT NULL,
  `anoPublicacao` year NOT NULL DEFAULT (0),
  `editora` varchar(50) NOT NULL DEFAULT '',
  `edicao` int NOT NULL DEFAULT (0),
  `estoque` int NOT NULL,
  `autor_codAutor` int NOT NULL,
  `categoria_codCategoria` int NOT NULL,
  `fornecedor_codFonecedor` int NOT NULL,
  PRIMARY KEY (`codLivro`,`autor_codAutor`,`categoria_codCategoria`,`fornecedor_codFonecedor`) USING BTREE,
  KEY `FK_livro_autor` (`autor_codAutor`),
  KEY `fk_livro_categoria1_idx` (`categoria_codCategoria`) USING BTREE,
  KEY `fornecedor_codFonecedor` (`fornecedor_codFonecedor`),
  CONSTRAINT `FK_categoria_codCategoria` FOREIGN KEY (`categoria_codCategoria`) REFERENCES `categoria` (`codCategoria`),
  CONSTRAINT `FK_livro_autor` FOREIGN KEY (`autor_codAutor`) REFERENCES `autor` (`codAutor`),
  CONSTRAINT `FK_livro_fornecedor` FOREIGN KEY (`fornecedor_codFonecedor`) REFERENCES `fornecedor` (`codFornecedor`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb3;

-- Copiando dados para a tabela bliblioteca_infog_sofiaeana.livro: ~9 rows (aproximadamente)
DELETE FROM `livro`;
INSERT INTO `livro` (`codLivro`, `nomeLivro`, `anoPublicacao`, `editora`, `edicao`, `estoque`, `autor_codAutor`, `categoria_codCategoria`, `fornecedor_codFonecedor`) VALUES
	(1, 'Orgulho e Preconceito', '0000', '', 0, 6, 1, 1, 0),
	(2, 'Razão e Sensibilidade', '0000', '', 0, 5, 1, 1, 0),
	(3, 'O Iluminado', '0000', '', 0, 9, 2, 2, 0),
	(4, 'O Senhor dos Anéis: A Sociedade do Anel', '0000', '', 0, 2, 3, 3, 0),
	(5, 'O Senhor dos Anéis: O Retorno do Rei', '0000', '', 0, 8, 3, 3, 0),
	(6, 'Duna', '0000', '', 0, 12, 4, 3, 0),
	(7, 'Dom Casmurro', '0000', '', 0, 6, 5, 1, 0),
	(8, 'plFGHXFGH', '2002', 'jipe', 3, 2, 5, 1, 5),
	(9, 'plFGHXFGH', '2005', 'jipe', 2, -2, 1, 1, 5);


-- Tabela de usuários (sessão / login)
CREATE TABLE IF NOT EXISTS `usuario` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `nomeusuario` VARCHAR(255) NOT NULL,
  `senhahash` VARCHAR(60) NOT NULL,
  `email` VARCHAR(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_nomeusuario` (`nomeusuario`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;

-- Tokens de recuperação de senha (temporários e de uso único)
CREATE TABLE IF NOT EXISTS `tokenrecuperacao` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `usuario_id` INT NOT NULL,
  `token` VARCHAR(100) NOT NULL,
  `expiracao` DATETIME NOT NULL,
  `usado` TINYINT(1) NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_token` (`token`),
  KEY `fk_token_usuario` (`usuario_id`),
  CONSTRAINT `fk_token_usuario` FOREIGN KEY (`usuario_id`) REFERENCES `usuario` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;

/*!40103 SET TIME_ZONE=IFNULL(@OLD_TIME_ZONE, 'system') */;
/*!40101 SET SQL_MODE=IFNULL(@OLD_SQL_MODE, '') */;
/*!40014 SET FOREIGN_KEY_CHECKS=IFNULL(@OLD_FOREIGN_KEY_CHECKS, 1) */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40111 SET SQL_NOTES=IFNULL(@OLD_SQL_NOTES, 1) */;
