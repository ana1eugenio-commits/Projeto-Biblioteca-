package com.mycompany.bibliotecasofiaana.modelo.dao;

import com.mycompany.bibliotecasofiaana.modelo.entidade.Emprestimo;
import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class EmprestimoDAO extends GenericoDAO<Emprestimo> {

    public void salvar(Emprestimo objEmprestimo) {
        String sql = "INSERT INTO emprestimo(dataEmprestimo, dataPrevistaDevolucao, dataDevolucao, multa, status, "
                + "cliente_codCliente) VALUES(?,?,?,?,?,?)";
        save(sql, objEmprestimo.getDataEmprestimo(), objEmprestimo.getDataPrevistaDevolucao(),
                objEmprestimo.getDataDevolucao(), objEmprestimo.getMulta(), objEmprestimo.getStatus(),
                objEmprestimo.getClienteCodCliente());
    }

    public void alterar(Emprestimo objEmprestimo) {
        String sql = "UPDATE emprestimo SET dataEmprestimo=?, dataPrevistaDevolucao=?, dataDevolucao=?, multa=?, status=?, "
                + "cliente_codCliente=? WHERE codEmprestimo=?";
        save(sql, objEmprestimo.getDataEmprestimo(), objEmprestimo.getDataPrevistaDevolucao(),
                objEmprestimo.getDataDevolucao(), objEmprestimo.getMulta(), objEmprestimo.getStatus(),
                objEmprestimo.getClienteCodCliente(), objEmprestimo.getCodEmprestimo());
    }

    public void excluir(Emprestimo objEmprestimo) {
        String sql = "DELETE FROM emprestimo WHERE codEmprestimo=?";
        save(sql, objEmprestimo.getCodEmprestimo());
    }

    public Emprestimo buscarPorId(int id) {
        String sql = "SELECT * FROM emprestimo WHERE codEmprestimo=?";
        return buscarPorId(sql, new EmprestimoRowMapper(), id);
    }

    /* Busca o empréstimo já com o nome do cliente */
    public Emprestimo buscarPorIdComCliente(int id) {
        String sql = "SELECT e.*, c.nomeCliente FROM emprestimo e "
                + "LEFT JOIN cliente c ON c.codCliente = e.cliente_codCliente "
                + "WHERE e.codEmprestimo=?";
        return buscarPorId(sql, new EmprestimoComClienteRowMapper(), id);
    }

    public List<Emprestimo> buscarTodos() {
        String sql = "SELECT * FROM emprestimo";
        return buscarTodos(sql, new EmprestimoRowMapper());
    }

    private static class EmprestimoRowMapper implements RowMapper<Emprestimo> {

        @Override
        public Emprestimo mapRow(ResultSet rs) throws SQLException {
            Emprestimo objEmprestimo = new Emprestimo();
            objEmprestimo.setCodEmprestimo(rs.getInt("codEmprestimo"));
            objEmprestimo.setDataEmprestimo(rs.getDate("dataEmprestimo"));
            objEmprestimo.setDataPrevistaDevolucao(rs.getDate("dataPrevistaDevolucao"));
            objEmprestimo.setDataDevolucao(rs.getDate("dataDevolucao"));
            BigDecimal multa = rs.getBigDecimal("multa");
            objEmprestimo.setMulta(multa);
            objEmprestimo.setStatus(rs.getString("status"));
            objEmprestimo.setClienteCodCliente(rs.getInt("cliente_codCliente"));
            System.out.println("Mapeando o objeto: " + objEmprestimo.toString());
            return objEmprestimo;
        }
    }

    private static class EmprestimoComClienteRowMapper implements RowMapper<Emprestimo> {

        @Override
        public Emprestimo mapRow(ResultSet rs) throws SQLException {
            Emprestimo obj = new Emprestimo();
            obj.setCodEmprestimo(rs.getInt("codEmprestimo"));
            obj.setDataEmprestimo(rs.getDate("dataEmprestimo"));
            obj.setDataPrevistaDevolucao(rs.getDate("dataPrevistaDevolucao"));
            obj.setDataDevolucao(rs.getDate("dataDevolucao"));
            obj.setMulta(rs.getBigDecimal("multa"));
            obj.setStatus(rs.getString("status"));
            obj.setClienteCodCliente(rs.getInt("cliente_codCliente"));
            obj.setNomeCliente(rs.getString("nomeCliente"));
            return obj;
        }
    }
}
