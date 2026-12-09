package com.mycompany.bibliotecasofiaana.modelo.entidade;

/**
 *
 * @author 16387412633
 */
public class Livro {

    private Integer codLivro;
    private String nomeLivro;
    private Integer anoPublicacao;
    private String editora;
    private Integer edicao;
    private Integer estoque;

    // Chaves estrangeiras (relacionamento N-para-1)
    private Integer autorCodAutor;
    private Integer categoriaCodCategoria;
    private Integer fornecedorCodFonecedor;

    public Livro() {
    }

    public Integer getCodLivro() {
        return codLivro;
    }

    public void setCodLivro(Integer codLivro) {
        this.codLivro = codLivro;
    }

    public String getNomeLivro() {
        return nomeLivro;
    }

    public void setNomeLivro(String nomeLivro) {
        this.nomeLivro = nomeLivro;
    }

    public Integer getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(Integer anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }

    public Integer getEdicao() {
        return edicao;
    }

    public void setEdicao(Integer edicao) {
        this.edicao = edicao;
    }

    public Integer getEstoque() {
        return estoque;
    }

    public void setEstoque(Integer estoque) {
        this.estoque = estoque;
    }

    public Integer getAutorCodAutor() {
        return autorCodAutor;
    }

    public void setAutorCodAutor(Integer autorCodAutor) {
        this.autorCodAutor = autorCodAutor;
    }

    public Integer getCategoriaCodCategoria() {
        return categoriaCodCategoria;
    }

    public void setCategoriaCodCategoria(Integer categoriaCodCategoria) {
        this.categoriaCodCategoria = categoriaCodCategoria;
    }

    public Integer getFornecedorCodFonecedor() {
        return fornecedorCodFonecedor;
    }

    public void setFornecedorCodFonecedor(Integer fornecedorCodFonecedor) {
        this.fornecedorCodFonecedor = fornecedorCodFonecedor;
    }

    @Override
    public String toString() {
        return "Livro{" + "codLivro=" + codLivro + ", nomeLivro=" + nomeLivro + '}';
    }
}
