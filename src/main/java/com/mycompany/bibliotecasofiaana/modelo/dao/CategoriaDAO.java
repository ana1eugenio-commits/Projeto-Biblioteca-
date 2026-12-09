package com.mycompany.bibliotecasofiaana.modelo.dao;

import com.mycompany.bibliotecasofiaana.modelo.entidade.Categoria;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class CategoriaDAO extends GenericoDAO<Categoria>{
    
    public void salvar(Categoria objCategoria){
        String sql = "INSERT INTO categoria(nomeCategoria) VALUES(?)";
        save(sql, objCategoria.getNomeCategoria());
    }
    
    public void alterar(Categoria objCategoria){
        String sql = "UPDATE categoria SET nomeCategoria=? WHERE codCategoria=?";
        save(sql, objCategoria.getNomeCategoria(), objCategoria.getCodCategoria());
    }
    
    public void excluir(Categoria objCategoria){
        String sql = "DELETE FROM categoria WHERE codCategoria=?";
        save(sql, objCategoria.getCodCategoria());
    }
    
    public Categoria buscarPorId(int id){
        String sql = "SELECT * FROM categoria WHERE codCategoria=?";
        return buscarPorId(sql, new CategoriaRowMapper(), id);
    }
    
    public List<Categoria> buscarTodos(){
        String sql = "SELECT * FROM categoria";
        return buscarTodos(sql, new CategoriaRowMapper());
    }
    
    private static class CategoriaRowMapper implements RowMapper<Categoria>{

        @Override
        public Categoria mapRow(ResultSet rs) throws SQLException {
            Categoria objCategoria = new Categoria();
            objCategoria.setCodCategoria(rs.getInt("codCategoria"));
            objCategoria.setNomeCategoria(rs.getString("nomeCategoria"));
            
            System.out.println("Mapeando o objeto: " + objCategoria.toString());
            return objCategoria;
        }
    }
}
