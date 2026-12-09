package com.mycompany.bibliotecasofiaana.modelo.dao;

import com.mycompany.bibliotecasofiaana.modelo.entidade.Fornecedor;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class FornecedorDAO extends GenericoDAO<Fornecedor> {

    public void salvar(Fornecedor objFornecedor) {
        String sql = "INSERT INTO fornecedor(nomeFornecedor, cnpj,cpf,email,telefone,endereco,cidade,estado) VALUES(?,?,?,?,?,?,?,?)";
        save(sql,objFornecedor.getNomeFornecedor(), objFornecedor.getCnpj(),objFornecedor.getCpf(),objFornecedor.getEmail(), objFornecedor.getTelefone(),objFornecedor.getEndereco(),objFornecedor.getCidade(),objFornecedor.getEstado());
    }

    public void alterar(Fornecedor objFornecedor) {
        String sql = "UPDATE fornecedor SET nomeFornecedor=?, cnpj=?,cpf=?,email=?,telefone=?,endereco=?,cidade=?, estado=? WHERE codFornecedor=?";
        save(sql, objFornecedor.getNomeFornecedor(), objFornecedor.getCnpj(),objFornecedor.getCpf(),objFornecedor.getEmail(), objFornecedor.getTelefone(),objFornecedor.getEndereco(),objFornecedor.getCidade(),objFornecedor.getEstado(), objFornecedor.getCodFornecedor());
    }

    public void excluir(Fornecedor objFornecedor) {
        String sql = "DELETE FROM fornecedor WHERE codFornecedor=?";
        save(sql, objFornecedor.getCodFornecedor());
    }

    public Fornecedor buscarPorId(int id) {
        String sql = "SELECT * FROM fornecedor WHERE codFornecedor=?";
        return buscarPorId(sql, new FornecedorRowMapper(), id);
    }

    public List<Fornecedor> buscarTodos() {
        String sql = "SELECT * FROM fornecedor";
        return buscarTodos(sql, new FornecedorRowMapper());
    }

    private static class FornecedorRowMapper implements RowMapper<Fornecedor> {
        @Override
        public Fornecedor mapRow(ResultSet rs) throws SQLException {
            Fornecedor objFornecedor = new Fornecedor();
            objFornecedor.setCodFornecedor(rs.getInt("codFornecedor"));
            objFornecedor.setNomeFornecedor(rs.getString("nomeFornecedor"));
            objFornecedor.setCnpj(rs.getString("cnpj"));
            objFornecedor.setCpf(rs.getString("cpf"));
            objFornecedor.setEmail(rs.getString("email"));
            objFornecedor.setTelefone(rs.getString("telefone"));
            objFornecedor.setEndereco(rs.getString("endereco"));
            objFornecedor.setCidade(rs.getString("cidade"));
            objFornecedor.setEstado(rs.getString("estado"));
            return objFornecedor;
        }
    }
}