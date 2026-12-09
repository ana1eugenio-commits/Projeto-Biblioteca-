package com.mycompany.bibliotecasofiaana.modelo.dao;

import com.mycompany.bibliotecasofiaana.modelo.entidade.ItensDoacao;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ItensDoacaoDAO extends GenericoDAO<ItensDoacao> {

    public void salvar(ItensDoacao objItensDoacao) {
        String sql = "INSERT INTO itensdoacoes(codDoacao, codLivro, quantidade) VALUES(?,?,?)";
        save(sql, objItensDoacao.getCodDoacao(), objItensDoacao.getCodLivro(), objItensDoacao.getQuantidade());
    }

    public void alterar(ItensDoacao objItensDoacao) {
        String sql = "UPDATE itensdoacoes SET quantidade=? WHERE codDoacao=? AND codLivro=?";
        save(sql, objItensDoacao.getQuantidade(), objItensDoacao.getCodDoacao(), objItensDoacao.getCodLivro());
    }

    /* Alterar permitindo trocar o livro do item (a chave é codDoacao + codLivro) */
    public void alterar(ItensDoacao objItensDoacao, int codLivroAntigo) {
        String sql = "UPDATE itensdoacoes SET codLivro=?, quantidade=? WHERE codDoacao=? AND codLivro=?";
        save(sql, objItensDoacao.getCodLivro(), objItensDoacao.getQuantidade(),
                objItensDoacao.getCodDoacao(), codLivroAntigo);
    }

    public void excluir(ItensDoacao objItensDoacao) {
        String sql = "DELETE FROM itensdoacoes WHERE codDoacao=? AND codLivro=?";
        save(sql, objItensDoacao.getCodDoacao(), objItensDoacao.getCodLivro());
    }

    public void excluirPorDoacao(int codDoacao) {
        String sql = "DELETE FROM itensdoacoes WHERE codDoacao=?";
        save(sql, codDoacao);
    }

    public List<ItensDoacao> buscarPorDoacao(int codDoacao) {
        String sql = "SELECT i.*, l.nomeLivro FROM itensdoacoes i "
                + "INNER JOIN livro l ON l.codLivro = i.codLivro "
                + "WHERE i.codDoacao = " + codDoacao;
        return buscarTodos(sql, new ItensDoacaoRowMapper());
    }

    public List<ItensDoacao> buscarTodos() {
        String sql = "SELECT i.*, l.nomeLivro FROM itensdoacoes i "
                + "INNER JOIN livro l ON l.codLivro = i.codLivro";
        return buscarTodos(sql, new ItensDoacaoRowMapper());
    }

    private static class ItensDoacaoRowMapper implements RowMapper<ItensDoacao> {

        @Override
        public ItensDoacao mapRow(ResultSet rs) throws SQLException {
            ItensDoacao obj = new ItensDoacao();
            obj.setCodDoacao(rs.getInt("codDoacao"));
            obj.setCodLivro(rs.getInt("codLivro"));
            obj.setQuantidade(rs.getInt("quantidade"));
            obj.setNomeLivro(rs.getString("nomeLivro"));
            System.out.println("Mapeando o objeto: " + obj.toString());
            return obj;
        }
    }
}
