package com.mycompany.bibliotecasofiaana.modelo.dao;

import com.mycompany.bibliotecasofiaana.modelo.entidade.Cliente;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ClienteDAO extends GenericoDAO<Cliente> {

    public void salvar(Cliente objCliente) {
        String sql = "INSERT INTO cliente(nomeCliente, cpf, email, telefone, endereco, cidade, estado) VALUES(?,?,?,?,?,?,?)";
        save(sql, objCliente.getNomeCliente(), objCliente.getCpf(), objCliente.getEmail(), 
             objCliente.getTelefone(), objCliente.getEndereco(), objCliente.getCidade(), objCliente.getEstado());
    }

    public void alterar(Cliente objCliente) {
        String sql = "UPDATE cliente SET nomeCliente=?, cpf=?, email=?, telefone=?, endereco=?, cidade=?, estado=? WHERE codCliente=?";
        save(sql, objCliente.getNomeCliente(), objCliente.getCpf(), objCliente.getEmail(), 
             objCliente.getTelefone(), objCliente.getEndereco(), objCliente.getCidade(), 
             objCliente.getEstado(), objCliente.getCodCliente());
    }

    public void excluir(Cliente objCliente) {
        String sql = "DELETE FROM cliente WHERE codCliente=?";
        save(sql, objCliente.getCodCliente());
    }

    public Cliente buscarPorId(int id) {
        String sql = "SELECT * FROM cliente WHERE codCliente=?";
        return buscarPorId(sql, new ClienteRowMapper(), id);
    }

    public List<Cliente> buscarTodos() {
        String sql = "SELECT * FROM cliente";
        return buscarTodos(sql, new ClienteRowMapper());
    }

    private static class ClienteRowMapper implements RowMapper<Cliente> {
        @Override
        public Cliente mapRow(ResultSet rs) throws SQLException {
            Cliente objCliente = new Cliente();
            objCliente.setCodCliente(rs.getInt("codCliente"));
            objCliente.setNomeCliente(rs.getString("nomeCliente"));
            objCliente.setCpf(rs.getString("cpf"));
            objCliente.setEmail(rs.getString("email"));
            objCliente.setTelefone(rs.getString("telefone"));
            objCliente.setEndereco(rs.getString("endereco"));
            objCliente.setCidade(rs.getString("cidade"));
            objCliente.setEstado(rs.getString("estado"));
            return objCliente;
        }
    }
}
