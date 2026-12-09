-- Consultas de conferência para os relatórios da Biblioteca Sofia Ana.
-- Execute no banco bliblioteca_infog_sofiaeana antes/depois de gerar os relatórios.

-- 1. Estoque negativo ou zerado.
SELECT codLivro, nomeLivro, estoque,
       CASE WHEN estoque < 0 THEN 'REVISAR: NEGATIVO'
            WHEN estoque = 0 THEN 'SEM EXEMPLARES'
            WHEN estoque <= 3 THEN 'ESTOQUE BAIXO'
            ELSE 'NORMAL' END AS situacao
FROM livro
WHERE estoque <= 3
ORDER BY estoque, nomeLivro;

-- 2. Empréstimos cuja devolução prevista é anterior à retirada.
SELECT codEmprestimo, dataEmprestimo, dataPrevistaDevolucao, status
FROM emprestimo
WHERE dataPrevistaDevolucao < dataEmprestimo;

-- 3. Registros marcados como atrasados, mas que já possuem data de devolução.
SELECT codEmprestimo, dataPrevistaDevolucao, dataDevolucao, status
FROM emprestimo
WHERE LOWER(COALESCE(status, '')) = 'atrasado'
  AND dataDevolucao IS NOT NULL;

-- 4. Doações ainda sem itens detalhados associados.
SELECT d.codDoacao, d.data_doacao, c.nomeCliente
FROM doacoes d
LEFT JOIN cliente c ON c.codCliente = d.codCliente
LEFT JOIN itensdoacoes i ON i.codDoacao = d.codDoacao
WHERE i.codDoacao IS NULL;

-- 5. CPFs duplicados em clientes.
SELECT cpf, COUNT(*) AS quantidade
FROM cliente
GROUP BY cpf
HAVING COUNT(*) > 1;
