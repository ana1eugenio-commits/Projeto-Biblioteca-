package com.mycompany.bibliotecasofiaana.modelo.entidade;

import java.sql.Date;

/**
 *
 * @author 16387412633
 */
public class Doacao {

    private Integer codDoacao;
    private Integer codCliente; // chave estrangeira (relacionamento N-para-1 com Cliente)
    private Date dataDoacao;
    private String descricao;

    // campo auxiliar (não existe na tabela) usado apenas para exibir o nome do cliente
    private String nomeCliente;

    public Doacao() {
    }

    public Integer getCodDoacao() {
        return codDoacao;
    }

    public void setCodDoacao(Integer codDoacao) {
        this.codDoacao = codDoacao;
    }

    public Integer getCodCliente() {
        return codCliente;
    }

    public void setCodCliente(Integer codCliente) {
        this.codCliente = codCliente;
    }

    public Date getDataDoacao() {
        return dataDoacao;
    }

    public void setDataDoacao(Date dataDoacao) {
        this.dataDoacao = dataDoacao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    @Override
    public String toString() {
        return "Doacao{" + "codDoacao=" + codDoacao + ", codCliente=" + codCliente + '}';
    }
}
