package com.mycompany.bibliotecasofiaana.relatorios;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Resultado tabular compartilhado pelas duas tecnologias de exportação. */
public class ResultadoRelatorio {
    private final List<String> colunas;
    private final List<List<Object>> linhas;

    public ResultadoRelatorio(List<String> colunas, List<List<Object>> linhas) {
        this.colunas = Collections.unmodifiableList(new ArrayList<>(colunas));
        List<List<Object>> copia = new ArrayList<>();
        for (List<Object> linha : linhas) {
            copia.add(Collections.unmodifiableList(new ArrayList<>(linha)));
        }
        this.linhas = Collections.unmodifiableList(copia);
    }

    public List<String> getColunas() { return colunas; }
    public List<List<Object>> getLinhas() { return linhas; }
}
