package com.mycompany.bibliotecasofiaana.modelo.entidade;

import java.sql.Date;

/**
 * Entidade de DETALHE do Empréstimo (tabela itensemprestimo).
 * Um Emprestimo (mestre) possui vários ItensEmprestimo (detalhe).
 */
public class ItensEmprestimo {

    private Integer codEmprestimo;      // FK -> emprestimo
    private Integer codLivro;           // FK -> livro
    private Date dataPrevistaDevolucao;
    private Date dataDevolucao;
    private String status;              // emprestado | devolvido | atrasado

    // campo auxiliar (não existe na tabela) usado apenas para exibir o nome do livro
    private String nomeLivro;

    public ItensEmprestimo() {
    }

    public Integer getCodEmprestimo() {
        return codEmprestimo;
    }

    public void setCodEmprestimo(Integer codEmprestimo) {
        this.codEmprestimo = codEmprestimo;
    }

    public Integer getCodLivro() {
        return codLivro;
    }

    public void setCodLivro(Integer codLivro) {
        this.codLivro = codLivro;
    }

    public Date getDataPrevistaDevolucao() {
        return dataPrevistaDevolucao;
    }

    public void setDataPrevistaDevolucao(Date dataPrevistaDevolucao) {
        this.dataPrevistaDevolucao = dataPrevistaDevolucao;
    }

    public Date getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(Date dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNomeLivro() {
        return nomeLivro;
    }

    public void setNomeLivro(String nomeLivro) {
        this.nomeLivro = nomeLivro;
    }

    @Override
    public String toString() {
        return "ItensEmprestimo{" + "codEmprestimo=" + codEmprestimo + ", codLivro=" + codLivro + ", status=" + status + '}';
    }
}
