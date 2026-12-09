/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bibliotecasofiaana.modelo.dao;

import com.mycompany.bibliotecasofiaana.modelo.entidade.Autor;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author 12972779614
 */
public class AutorDAO extends GenericoDAO<Autor> {

    public void salvar(Autor objAutor) {
        String sql = "INSERT INTO autor(nomeAutor, dataNascimento, nacionalidade, dataFalecimento) VALUES(?,?,?,?)";
        save(sql, objAutor.getNomeAutor(), objAutor.getDataNascimento(), objAutor.getNacionalidade(), objAutor.getDataFalecimento());
    }

    public void alterar(Autor objAutor) {
        String sql = "UPDATE autor SET nomeAutor=?, dataNascimento=?, nacionalidade=?, dataFalecimento=? WHERE codAutor=?";
        save(sql, objAutor.getNomeAutor(), objAutor.getDataNascimento(), objAutor.getNacionalidade(), objAutor.getDataFalecimento(), objAutor.getCodAutor());
    }

    public void excluir(Autor objAutor) {
        String sql = "DELETE FROM autor WHERE codAutor=?";
        save(sql, objAutor.getCodAutor());
    }

    public Autor buscarPorAutorPorId(int id) {
        String sql = "SELECT * FROM autor WHERE codAutor=?";
        return buscarPorId(sql, new AutorRowMapper(), id);
    }

    public List<Autor> buscarTodosAutores() {
        String sql = "SELECT * FROM autor";
        return buscarTodos(sql, new AutorRowMapper());
    }

    public List<Autor> buscarTodos() {
        return buscarTodosAutores();
    }

    private static class AutorRowMapper implements RowMapper<Autor> {

        @Override
        public Autor mapRow(ResultSet rs) throws SQLException {
            Autor objAutor = new Autor();
            objAutor.setCodAutor(rs.getInt("codAutor"));
            objAutor.setNomeAutor(rs.getString("nomeAutor"));
            objAutor.setDataNascimento(rs.getDate("dataNascimento"));
            objAutor.setNacionalidade(rs.getString("nacionalidade"));
            objAutor.setDataFalecimento(rs.getDate("dataFalecimento"));
            System.out.println("Mapeando o objeto: " + objAutor.toString());
            return objAutor;
        }
    }
}
