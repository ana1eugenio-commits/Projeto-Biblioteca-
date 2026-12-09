/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bibliotecasofiaana.modelo.entidade;

/**
 *
 * @author 16387412633
 */
import java.sql.Date;

public class Autor {
    private Integer codAutor;
    private String nomeAutor;
    private Date dataNascimento;
    private String nacionalidade;
    private Date dataFalecimento;
    
    public Autor() {
    }
    public Integer getCodAutor() {
        return codAutor;
    }
    public void setCodAutor(Integer codAutor) {
        this.codAutor = codAutor;
    }
    public String getNomeAutor() {
        return nomeAutor;
    }
    public void setNomeAutor(String nomeAutor) {
        this.nomeAutor = nomeAutor;
    }
    public Date getDataNascimento() {
        return dataNascimento;
    }
    public void setDataNascimento(Date dataNascimento) {
        this.dataNascimento = dataNascimento;
    }
    public String getNacionalidade() {
        return nacionalidade;
    }
    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }
    public Date getDataFalecimento() {
        return dataFalecimento;
    }
    public void setDataFalecimento(Date dataFalecimento) {
        this.dataFalecimento = dataFalecimento;
    }
}
