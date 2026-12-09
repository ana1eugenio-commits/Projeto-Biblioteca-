package com.mycompany.bibliotecasofiaana.relatorios;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Catálogo central dos relatórios disponíveis. As consultas são fixas e os
 * valores de período são sempre enviados por PreparedStatement.
 */
public final class DefinicaoRelatorio {

    public enum Tecnologia {
        JASPER_PDF,
        APACHE_POI_EXCEL
    }

    private final String id;
    private final String titulo;
    private final String descricao;
    private final String finalidade;
    private final String sql;
    private final Tecnologia tecnologia;
    private final boolean permitePeriodo;

    private DefinicaoRelatorio(String id, String titulo, String descricao,
            String finalidade, String sql, Tecnologia tecnologia,
            boolean permitePeriodo) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.finalidade = finalidade;
        this.sql = sql;
        this.tecnologia = tecnologia;
        this.permitePeriodo = permitePeriodo;
    }

    private static final List<DefinicaoRelatorio> TODOS = Collections.unmodifiableList(Arrays.asList(
        new DefinicaoRelatorio(
            "catalogo-livros", "Catálogo geral de livros",
            "Lista os livros cadastrados, seus autores, categorias e quantidades em estoque.",
            "Consultar o acervo e localizar rapidamente títulos e exemplares.",
            "SELECT l.codLivro AS `Código`, l.nomeLivro AS `Livro`, "
            + "COALESCE(a.nomeAutor, 'Não informado') AS `Autor`, "
            + "COALESCE(c.nomeCategoria, 'Sem categoria') AS `Categoria`, "
            + "l.estoque AS `Estoque` "
            + "FROM livro l LEFT JOIN autor a ON a.codAutor = l.autor_codAutor "
            + "LEFT JOIN categoria c ON c.codCategoria = l.categoria_codCategoria "
            + "ORDER BY l.nomeLivro",
            Tecnologia.JASPER_PDF, false
        ),
        new DefinicaoRelatorio(
            "livros-categoria", "Livros por categoria",
            "Agrupa o acervo por categoria e apresenta títulos e exemplares cadastrados.",
            "Identificar as categorias mais representadas e orientar futuras aquisições.",
            "SELECT c.nomeCategoria AS `Categoria`, COUNT(l.codLivro) AS `Títulos`, "
            + "COALESCE(SUM(l.estoque), 0) AS `Exemplares em estoque` "
            + "FROM categoria c LEFT JOIN livro l ON l.categoria_codCategoria = c.codCategoria "
            + "GROUP BY c.codCategoria, c.nomeCategoria ORDER BY COUNT(l.codLivro) DESC, c.nomeCategoria",
            Tecnologia.JASPER_PDF, false
        ),
        new DefinicaoRelatorio(
            "livros-autor", "Acervo por autor",
            "Mostra a quantidade de títulos e exemplares relacionados a cada autor.",
            "Visualizar a representatividade dos autores e lacunas do acervo.",
            "SELECT a.nomeAutor AS `Autor`, a.nacionalidade AS `Nacionalidade`, "
            + "COUNT(l.codLivro) AS `Títulos`, COALESCE(SUM(l.estoque), 0) AS `Exemplares` "
            + "FROM autor a LEFT JOIN livro l ON l.autor_codAutor = a.codAutor "
            + "GROUP BY a.codAutor, a.nomeAutor, a.nacionalidade "
            + "ORDER BY COUNT(l.codLivro) DESC, a.nomeAutor",
            Tecnologia.JASPER_PDF, false
        ),
        new DefinicaoRelatorio(
            "estoque", "Situação do estoque",
            "Classifica os livros por quantidade disponível, destacando estoque baixo, zerado ou negativo.",
            "Priorizar reposição e corrigir inconsistências de quantidade.",
            "SELECT l.nomeLivro AS `Livro`, COALESCE(a.nomeAutor, 'Não informado') AS `Autor`, "
            + "l.estoque AS `Quantidade`, "
            + "CASE WHEN l.estoque < 0 THEN 'ERRO: estoque negativo' "
            + "WHEN l.estoque = 0 THEN 'Sem exemplares' "
            + "WHEN l.estoque <= 3 THEN 'Estoque baixo' ELSE 'Normal' END AS `Situação` "
            + "FROM livro l LEFT JOIN autor a ON a.codAutor = l.autor_codAutor "
            + "ORDER BY l.estoque ASC, l.nomeLivro",
            Tecnologia.JASPER_PDF, false
        ),
        new DefinicaoRelatorio(
            "emprestimos-status", "Empréstimos por situação",
            "Resume a quantidade de empréstimos agrupada pelo status registrado no sistema.",
            "Acompanhar o volume de empréstimos e verificar a necessidade de cobrança ou devolução.",
            "SELECT COALESCE(NULLIF(e.status, ''), 'Sem status') AS `Situação`, "
            + "COUNT(*) AS `Quantidade de empréstimos` "
            + "FROM emprestimo e "
            + "WHERE (? IS NULL OR e.dataEmprestimo >= ?) AND (? IS NULL OR e.dataEmprestimo <= ?) "
            + "GROUP BY COALESCE(NULLIF(e.status, ''), 'Sem status') "
            + "ORDER BY COUNT(*) DESC, `Situação`",
            Tecnologia.JASPER_PDF, true
        ),
        new DefinicaoRelatorio(
            "emprestimos-atrasados", "Empréstimos em atraso",
            "Lista empréstimos marcados como atrasados ou ainda não devolvidos após a data prevista.",
            "Entrar em contato com os clientes e recuperar livros que deveriam ter sido devolvidos.",
            "SELECT e.codEmprestimo AS `Empréstimo`, c.nomeCliente AS `Cliente`, "
            + "COALESCE(l.nomeLivro, 'Livro não identificado') AS `Livro`, "
            + "e.dataEmprestimo AS `Data do empréstimo`, "
            + "e.dataPrevistaDevolucao AS `Devolução prevista`, "
            + "CASE WHEN e.dataDevolucao IS NOT NULL AND e.dataDevolucao > e.dataPrevistaDevolucao "
            + "THEN DATEDIFF(e.dataDevolucao, e.dataPrevistaDevolucao) "
            + "WHEN e.dataDevolucao IS NULL AND e.dataPrevistaDevolucao < CURDATE() "
            + "THEN GREATEST(DATEDIFF(CURDATE(), e.dataPrevistaDevolucao), 0) ELSE 0 END AS `Dias em atraso`, "
            + "COALESCE(e.status, 'Sem status') AS `Status informado` "
            + "FROM emprestimo e LEFT JOIN cliente c ON c.codCliente = e.cliente_codCliente "
            + "LEFT JOIN livro l ON l.codLivro = e.livro_codLivro "
            + "WHERE (LOWER(COALESCE(e.status, '')) = 'atrasado' "
            + "OR (e.dataDevolucao IS NULL AND e.dataPrevistaDevolucao < CURDATE()) "
            + "OR (e.dataDevolucao IS NOT NULL AND e.dataDevolucao > e.dataPrevistaDevolucao)) "
            + "AND (? IS NULL OR e.dataPrevistaDevolucao >= ?) "
            + "AND (? IS NULL OR e.dataPrevistaDevolucao <= ?) "
            + "ORDER BY e.dataPrevistaDevolucao ASC",
            Tecnologia.APACHE_POI_EXCEL, true
        ),
        new DefinicaoRelatorio(
            "historico-emprestimos", "Histórico de empréstimos",
            "Apresenta o histórico de empréstimos com cliente, livro, datas, status e multa.",
            "Consultar movimentações, conferir devoluções e apoiar o atendimento ao usuário.",
            "SELECT e.codEmprestimo AS `Empréstimo`, c.nomeCliente AS `Cliente`, "
            + "COALESCE(l.nomeLivro, 'Livro não identificado') AS `Livro`, "
            + "e.dataEmprestimo AS `Retirada`, e.dataPrevistaDevolucao AS `Prevista`, "
            + "e.dataDevolucao AS `Devolução efetiva`, COALESCE(e.status, 'Sem status') AS `Situação`, "
            + "e.multa AS `Multa` "
            + "FROM emprestimo e LEFT JOIN cliente c ON c.codCliente = e.cliente_codCliente "
            + "LEFT JOIN livro l ON l.codLivro = e.livro_codLivro "
            + "WHERE (? IS NULL OR e.dataEmprestimo >= ?) AND (? IS NULL OR e.dataEmprestimo <= ?) "
            + "ORDER BY e.dataEmprestimo DESC, e.codEmprestimo DESC",
            Tecnologia.APACHE_POI_EXCEL, true
        ),
        new DefinicaoRelatorio(
            "doacoes", "Doações por período",
            "Relaciona doadores, datas e livros/quantidades detalhados para cada doação.",
            "Reconhecer doadores e acompanhar a entrada de obras no acervo.",
            "SELECT d.codDoacao AS `Doação`, d.data_doacao AS `Data`, c.nomeCliente AS `Doador`, "
            + "COALESCE(GROUP_CONCAT(DISTINCT li.nomeLivro ORDER BY li.nomeLivro SEPARATOR ', '), "
            + "'Itens não detalhados') AS `Livros`, "
            + "COALESCE(SUM(it.quantidade), 0) AS `Quantidade informada`, "
            + "COALESCE(d.descricao, '') AS `Descrição` "
            + "FROM doacoes d LEFT JOIN cliente c ON c.codCliente = d.codCliente "
            + "LEFT JOIN itensdoacoes it ON it.codDoacao = d.codDoacao "
            + "LEFT JOIN livro li ON li.codLivro = it.codLivro "
            + "WHERE (? IS NULL OR d.data_doacao >= ?) AND (? IS NULL OR d.data_doacao <= ?) "
            + "GROUP BY d.codDoacao, d.data_doacao, c.nomeCliente, d.descricao "
            + "ORDER BY d.data_doacao DESC, d.codDoacao DESC",
            Tecnologia.APACHE_POI_EXCEL, true
        ),
        new DefinicaoRelatorio(
            "clientes-atividade", "Clientes e atividade de empréstimos",
            "Lista os clientes e o total de empréstimos associados a cada cadastro.",
            "Identificar usuários frequentes e organizar ações de relacionamento com leitores.",
            "SELECT c.codCliente AS `Código`, c.nomeCliente AS `Cliente`, c.cidade AS `Cidade`, "
            + "c.estado AS `Estado`, c.email AS `E-mail`, COUNT(e.codEmprestimo) AS `Empréstimos` "
            + "FROM cliente c LEFT JOIN emprestimo e ON e.cliente_codCliente = c.codCliente "
            + "GROUP BY c.codCliente, c.nomeCliente, c.cidade, c.estado, c.email "
            + "ORDER BY COUNT(e.codEmprestimo) DESC, c.nomeCliente",
            Tecnologia.APACHE_POI_EXCEL, false
        ),
        new DefinicaoRelatorio(
            "agenda-eventos", "Agenda de eventos",
            "Mostra os eventos cadastrados, data, horário, capacidade e situação em relação à data atual.",
            "Planejar atividades e verificar a capacidade prevista para cada evento.",
            "SELECT e.nomeEvento AS `Evento`, e.dataEvento AS `Data`, e.horaEvento AS `Horário`, "
            + "e.capacidade AS `Capacidade`, e.descricao AS `Descrição`, "
            + "CASE WHEN e.dataEvento >= CURDATE() THEN 'Agendado' ELSE 'Realizado' END AS `Situação` "
            + "FROM evento e WHERE (? IS NULL OR e.dataEvento >= ?) AND (? IS NULL OR e.dataEvento <= ?) "
            + "ORDER BY e.dataEvento ASC, e.horaEvento ASC",
            Tecnologia.APACHE_POI_EXCEL, true
        )
    ));

    public static List<DefinicaoRelatorio> todos() {
        return TODOS;
    }

    public static DefinicaoRelatorio buscar(String id) {
        if (id == null) return null;
        for (DefinicaoRelatorio definicao : TODOS) {
            if (definicao.id.equals(id)) return definicao;
        }
        return null;
    }

    public String getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getDescricao() { return descricao; }
    public String getFinalidade() { return finalidade; }
    public String getSql() { return sql; }
    public Tecnologia getTecnologia() { return tecnologia; }
    public boolean isPermitePeriodo() { return permitePeriodo; }
    public String getFormato() {
        return tecnologia == Tecnologia.JASPER_PDF ? "pdf" : "xlsx";
    }
    public String getNomeTecnologia() {
        return tecnologia == Tecnologia.JASPER_PDF ? "JasperReports • PDF" : "Apache POI • Excel";
    }
}
