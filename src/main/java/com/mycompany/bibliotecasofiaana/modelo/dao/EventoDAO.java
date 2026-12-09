package com.mycompany.bibliotecasofiaana.modelo.dao;

import com.mycompany.bibliotecasofiaana.modelo.entidade.Evento;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class EventoDAO extends GenericoDAO<Evento> {

    public void salvar(Evento objEvento) {
        String sql = "INSERT INTO evento(nomeEvento, descricao, dataEvento, horaEvento, capacidade) VALUES(?,?,?,?,?)";
        save(sql, objEvento.getNomeEvento(), objEvento.getDescricao(), objEvento.getDataEvento(), 
             objEvento.getHoraEvento(), objEvento.getCapacidade());
    }

    public void alterar(Evento objEvento) {
        String sql = "UPDATE evento SET nomeEvento=?, descricao=?, dataEvento=?, horaEvento=?, capacidade=? WHERE codEvento=?";
        save(sql, objEvento.getNomeEvento(), objEvento.getDescricao(), objEvento.getDataEvento(), 
             objEvento.getHoraEvento(), objEvento.getCapacidade(), objEvento.getCodEvento());
    }

    public void excluir(Evento objEvento) {
        String sql = "DELETE FROM evento WHERE codEvento=?";
        save(sql, objEvento.getCodEvento());
    }

    public Evento buscarPorId(int id) {
        String sql = "SELECT * FROM evento WHERE codEvento=?";
        return buscarPorId(sql, new EventoRowMapper(), id);
    }

    public List<Evento> buscarTodos() {
        String sql = "SELECT * FROM evento";
        return buscarTodos(sql, new EventoRowMapper());
    }

    private static class EventoRowMapper implements RowMapper<Evento> {
        @Override
        public Evento mapRow(ResultSet rs) throws SQLException {
            Evento objEvento = new Evento();
            objEvento.setCodEvento(rs.getInt("codEvento"));
            objEvento.setNomeEvento(rs.getString("nomeEvento"));
            objEvento.setDescricao(rs.getString("descricao"));
            objEvento.setDataEvento(rs.getDate("dataEvento"));
            objEvento.setHoraEvento(rs.getTime("horaEvento"));
            objEvento.setCapacidade(rs.getInt("capacidade"));
            
            System.out.println("Mapeando o objeto: " + objEvento.toString());
            return objEvento;
        }
    }
}
