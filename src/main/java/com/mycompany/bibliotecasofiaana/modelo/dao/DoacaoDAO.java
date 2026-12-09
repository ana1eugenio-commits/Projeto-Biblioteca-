package com.mycompany.bibliotecasofiaana.modelo.dao;

import com.mycompany.bibliotecasofiaana.modelo.entidade.Doacao;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class DoacaoDAO extends GenericoDAO<Doacao> {

    public void salvar(Doacao objDoacao) {
        String sql = "INSERT INTO doacoes(codCliente, data_doacao, descricao) VALUES(?,?,?)";
        save(sql, objDoacao.getCodCliente(), objDoacao.getDataDoacao(), objDoacao.getDescricao());
    }

    public void alterar(Doacao objDoacao) {
        String sql = "UPDATE doacoes SET codCliente=?, data_doacao=?, descricao=? WHERE codDoacao=?";
        save(sql, objDoacao.getCodCliente(), objDoacao.getDataDoacao(), objDoacao.getDescricao(), objDoacao.getCodDoacao());
    }

    public void excluir(Doacao objDoacao) {
        String sql = "DELETE FROM doacoes WHERE codDoacao=?";
        save(sql, objDoacao.getCodDoacao());
    }

    public Doacao buscarPorId(int id) {
        String sql = "SELECT * FROM doacoes WHERE codDoacao=?";
        return buscarPorId(sql, new DoacaoRowMapper(), id);
    }

    /* Busca a doação já com o nome do cliente que RECEBEU a doação */
    public Doacao buscarPorIdComCliente(int id) {
        String sql = "SELECT d.*, c.nomeCliente FROM doacoes d "
                + "LEFT JOIN cliente c ON c.codCliente = d.codCliente "
                + "WHERE d.codDoacao=?";
        return buscarPorId(sql, new DoacaoComClienteRowMapper(), id);
    }

    public List<Doacao> buscarTodos() {
        String sql = "SELECT * FROM doacoes";
        return buscarTodos(sql, new DoacaoRowMapper());
    }

    private static class DoacaoRowMapper implements RowMapper<Doacao> {

        @Override
        public Doacao mapRow(ResultSet rs) throws SQLException {
            Doacao objDoacao = new Doacao();
            objDoacao.setCodDoacao(rs.getInt("codDoacao"));
            objDoacao.setCodCliente(rs.getInt("codCliente"));
            objDoacao.setDataDoacao(rs.getDate("data_doacao"));
            objDoacao.setDescricao(rs.getString("descricao"));
            System.out.println("Mapeando o objeto: " + objDoacao.toString());
            return objDoacao;
        }
    }

    private static class DoacaoComClienteRowMapper implements RowMapper<Doacao> {

        @Override
        public Doacao mapRow(ResultSet rs) throws SQLException {
            Doacao objDoacao = new Doacao();
            objDoacao.setCodDoacao(rs.getInt("codDoacao"));
            objDoacao.setCodCliente(rs.getInt("codCliente"));
            objDoacao.setDataDoacao(rs.getDate("data_doacao"));
            objDoacao.setDescricao(rs.getString("descricao"));
            objDoacao.setNomeCliente(rs.getString("nomeCliente"));
            return objDoacao;
        }
    }
}
