package com.mycompany.bibliotecasofiaana.modelo.entidade;

import java.sql.Date;
import java.math.BigDecimal;

/**
 *
 * @author 16387412633
 */
public class Emprestimo {

    private Integer codEmprestimo;
    private Date dataEmprestimo;
    private Date dataPrevistaDevolucao;
    private Date dataDevolucao;
    private BigDecimal multa;
    private String status;

    // Chave estrangeira (relacionamento N-para-1).
    // OBS: os livros do empréstimo agora ficam na tabela de DETALHE "itensemprestimo".
    private Integer clienteCodCliente;

    // campo auxiliar (não existe na tabela) usado apenas para exibir o nome do cliente
    private String nomeCliente;

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public Emprestimo() {
    }

    public Integer getCodEmprestimo() {
        return codEmprestimo;
    }

    public void setCodEmprestimo(Integer codEmprestimo) {
        this.codEmprestimo = codEmprestimo;
    }

    public Date getDataEmprestimo() {
        return dataEmprestimo;
    }

    public void setDataEmprestimo(Date dataEmprestimo) {
        this.dataEmprestimo = dataEmprestimo;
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

    public BigDecimal getMulta() {
        return multa;
    }

    public void setMulta(BigDecimal multa) {
        this.multa = multa;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getClienteCodCliente() {
        return clienteCodCliente;
    }

    public void setClienteCodCliente(Integer clienteCodCliente) {
        this.clienteCodCliente = clienteCodCliente;
    }

    @Override
    public String toString() {
        return "Emprestimo{" + "codEmprestimo=" + codEmprestimo + ", clienteCodCliente=" + clienteCodCliente + '}';
    }
}
