package com.mycompany.bibliotecasofiaana.modelo.dao;

import com.mycompany.bibliotecasofiaana.modelo.entidade.Livro;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class LivroDAO extends GenericoDAO<Livro> {

    public boolean salvar(Livro objLivro) {
        String sql = "INSERT INTO livro(nomeLivro, anoPublicacao, editora, edicao, estoque, "
                + "autor_codAutor, categoria_codCategoria, fornecedor_codFonecedor) VALUES(?,?,?,?,?,?,?,?)";
        return save(sql, objLivro.getNomeLivro(), objLivro.getAnoPublicacao(), objLivro.getEditora(),
                objLivro.getEdicao(), objLivro.getEstoque(), objLivro.getAutorCodAutor(),
                objLivro.getCategoriaCodCategoria(), objLivro.getFornecedorCodFonecedor());
    }

    public boolean alterar(Livro objLivro) {
        String sql = "UPDATE livro SET nomeLivro=?, anoPublicacao=?, editora=?, edicao=?, estoque=?, "
                + "autor_codAutor=?, categoria_codCategoria=?, fornecedor_codFonecedor=? WHERE codLivro=?";
        return save(sql, objLivro.getNomeLivro(), objLivro.getAnoPublicacao(), objLivro.getEditora(),
                objLivro.getEdicao(), objLivro.getEstoque(), objLivro.getAutorCodAutor(),
                objLivro.getCategoriaCodCategoria(), objLivro.getFornecedorCodFonecedor(), objLivro.getCodLivro());
    }

    public void excluir(Livro objLivro) {
        String sql = "DELETE FROM livro WHERE codLivro=?";
        save(sql, objLivro.getCodLivro());
    }

    public Livro buscarPorId(int id) {
        String sql = "SELECT * FROM livro WHERE codLivro=?";
        return buscarPorId(sql, new LivroRowMapper(), id);
    }

    public List<Livro> buscarTodos() {
        String sql = "SELECT * FROM livro";
        return buscarTodos(sql, new LivroRowMapper());
    }

    private static class LivroRowMapper implements RowMapper<Livro> {

        @Override
        public Livro mapRow(ResultSet rs) throws SQLException {
            Livro objLivro = new Livro();
            objLivro.setCodLivro(rs.getInt("codLivro"));
            objLivro.setNomeLivro(rs.getString("nomeLivro"));
            objLivro.setAnoPublicacao(rs.getInt("anoPublicacao"));
            objLivro.setEditora(rs.getString("editora"));
            objLivro.setEdicao(rs.getInt("edicao"));
            objLivro.setEstoque(rs.getInt("estoque"));
            objLivro.setAutorCodAutor(rs.getInt("autor_codAutor"));
            objLivro.setCategoriaCodCategoria(rs.getInt("categoria_codCategoria"));
            objLivro.setFornecedorCodFonecedor(rs.getInt("fornecedor_codFonecedor"));
            System.out.println("Mapeando o objeto: " + objLivro.toString());
            return objLivro;
        }
    }
}
