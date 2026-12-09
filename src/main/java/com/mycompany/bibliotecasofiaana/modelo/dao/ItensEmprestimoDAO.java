package com.mycompany.bibliotecasofiaana.modelo.dao;

import com.mycompany.bibliotecasofiaana.modelo.entidade.ItensEmprestimo;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ItensEmprestimoDAO extends GenericoDAO<ItensEmprestimo> {

    public void salvar(ItensEmprestimo obj) {
        String sql = "INSERT INTO itensemprestimo(codEmprestimo, codLivro, data_prevista_devolucao, data_devolucao, status) "
                + "VALUES(?,?,?,?,?)";
        save(sql, obj.getCodEmprestimo(), obj.getCodLivro(), obj.getDataPrevistaDevolucao(),
                obj.getDataDevolucao(), obj.getStatus());
    }

    public void alterar(ItensEmprestimo obj) {
        String sql = "UPDATE itensemprestimo SET data_prevista_devolucao=?, data_devolucao=?, status=? "
                + "WHERE codEmprestimo=? AND codLivro=?";
        save(sql, obj.getDataPrevistaDevolucao(), obj.getDataDevolucao(), obj.getStatus(),
                obj.getCodEmprestimo(), obj.getCodLivro());
    }

    /* Alterar permitindo trocar o livro do item (a chave é codEmprestimo + codLivro) */
    public void alterar(ItensEmprestimo obj, int codLivroAntigo) {
        String sql = "UPDATE itensemprestimo SET codLivro=?, data_prevista_devolucao=?, data_devolucao=?, status=? "
                + "WHERE codEmprestimo=? AND codLivro=?";
        save(sql, obj.getCodLivro(), obj.getDataPrevistaDevolucao(), obj.getDataDevolucao(),
                obj.getStatus(), obj.getCodEmprestimo(), codLivroAntigo);
    }

    public void excluir(ItensEmprestimo obj) {
        String sql = "DELETE FROM itensemprestimo WHERE codEmprestimo=? AND codLivro=?";
        save(sql, obj.getCodEmprestimo(), obj.getCodLivro());
    }

    public void excluirPorEmprestimo(int codEmprestimo) {
        String sql = "DELETE FROM itensemprestimo WHERE codEmprestimo=?";
        save(sql, codEmprestimo);
    }

    public List<ItensEmprestimo> buscarPorEmprestimo(int codEmprestimo) {
        String sql = "SELECT i.*, l.nomeLivro FROM itensemprestimo i "
                + "INNER JOIN livro l ON l.codLivro = i.codLivro "
                + "WHERE i.codEmprestimo = " + codEmprestimo;
        return buscarTodos(sql, new ItensEmprestimoRowMapper());
    }

    public List<ItensEmprestimo> buscarTodos() {
        String sql = "SELECT i.*, l.nomeLivro FROM itensemprestimo i "
                + "INNER JOIN livro l ON l.codLivro = i.codLivro";
        return buscarTodos(sql, new ItensEmprestimoRowMapper());
    }

    private static class ItensEmprestimoRowMapper implements RowMapper<ItensEmprestimo> {

        @Override
        public ItensEmprestimo mapRow(ResultSet rs) throws SQLException {
            ItensEmprestimo obj = new ItensEmprestimo();
            obj.setCodEmprestimo(rs.getInt("codEmprestimo"));
            obj.setCodLivro(rs.getInt("codLivro"));
            obj.setDataPrevistaDevolucao(rs.getDate("data_prevista_devolucao"));
            obj.setDataDevolucao(rs.getDate("data_devolucao"));
            obj.setStatus(rs.getString("status"));
            obj.setNomeLivro(rs.getString("nomeLivro"));
            System.out.println("Mapeando o objeto: " + obj.toString());
            return obj;
        }
    }
}
