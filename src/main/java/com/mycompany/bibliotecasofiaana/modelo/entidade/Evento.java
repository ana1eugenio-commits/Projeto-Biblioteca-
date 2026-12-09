package com.mycompany.bibliotecasofiaana.modelo.entidade;

import java.sql.Date;
import java.sql.Time;

/**
 *
 * @author 16387412633
 */
public class Evento {
    private Integer codEvento;
    private String nomeEvento;
    private String descricao;
    private Date dataEvento;
    private Time horaEvento;
    private Integer capacidade;
    
    public Evento() {
    }

    public Integer getCodEvento() {
        return codEvento;
    }

    public void setCodEvento(Integer codEvento) {
        this.codEvento = codEvento;
    }

    public String getNomeEvento() {
        return nomeEvento;
    }

    public void setNomeEvento(String nomeEvento) {
        this.nomeEvento = nomeEvento;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Date getDataEvento() {
        return dataEvento;
    }

    public void setDataEvento(Date dataEvento) {
        this.dataEvento = dataEvento;
    }

    public Time getHoraEvento() {
        return horaEvento;
    }

    public void setHoraEvento(Time horaEvento) {
        this.horaEvento = horaEvento;
    }

    public Integer getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(Integer capacidade) {
        this.capacidade = capacidade;
    }

    @Override
    public String toString() {
        return "Evento{" + "codEvento=" + codEvento + ", nomeEvento=" + nomeEvento + '}';
    }
}
