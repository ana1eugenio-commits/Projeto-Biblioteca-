package com.mycompany.bibliotecasofiaana.modelo.entidade;

/**
 * Entidade de DETALHE da Doação (tabela itensdoacoes).
 * Uma Doação (mestre) possui vários ItensDoacao (detalhe).
 */
public class ItensDoacao {

    private Integer codDoacao;   // FK -> doacoes
    private Integer codLivro;    // FK -> livro
    private Integer quantidade;

    // campo auxiliar (não existe na tabela) usado apenas para exibir o nome do livro
    private String nomeLivro;

    public ItensDoacao() {
    }

    public Integer getCodDoacao() {
        return codDoacao;
    }

    public void setCodDoacao(Integer codDoacao) {
        this.codDoacao = codDoacao;
    }

    public Integer getCodLivro() {
        return codLivro;
    }

    public void setCodLivro(Integer codLivro) {
        this.codLivro = codLivro;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public String getNomeLivro() {
        return nomeLivro;
    }

    public void setNomeLivro(String nomeLivro) {
        this.nomeLivro = nomeLivro;
    }

    @Override
    public String toString() {
        return "ItensDoacao{" + "codDoacao=" + codDoacao + ", codLivro=" + codLivro + ", quantidade=" + quantidade + '}';
    }
}
