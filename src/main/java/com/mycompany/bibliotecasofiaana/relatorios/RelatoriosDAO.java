package com.mycompany.bibliotecasofiaana.relatorios;

import com.mycompany.bibliotecasofiaana.modelo.dao.ConnectionFactory;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

/** Executa somente consultas SELECT previamente cadastradas em DefinicaoRelatorio. */
public class RelatoriosDAO {

    public ResultadoRelatorio executar(DefinicaoRelatorio definicao, Date dataInicio, Date dataFim)
            throws SQLException {
        List<String> colunas = new ArrayList<>();
        List<List<Object>> linhas = new ArrayList<>();

        try (Connection conexao = ConnectionFactory.getInstance().getConnection();
             PreparedStatement comando = conexao.prepareStatement(definicao.getSql())) {

            if (definicao.isPermitePeriodo()) {
                definirData(comando, 1, dataInicio);
                definirData(comando, 2, dataInicio);
                definirData(comando, 3, dataFim);
                definirData(comando, 4, dataFim);
            }

            try (ResultSet resultado = comando.executeQuery()) {
                ResultSetMetaData metadados = resultado.getMetaData();
                int totalColunas = metadados.getColumnCount();
                for (int i = 1; i <= totalColunas; i++) {
                    String titulo = metadados.getColumnLabel(i);
                    colunas.add(titulo == null || titulo.trim().isEmpty()
                            ? metadados.getColumnName(i) : titulo);
                }

                while (resultado.next()) {
                    List<Object> linha = new ArrayList<>();
                    for (int i = 1; i <= totalColunas; i++) {
                        linha.add(resultado.getObject(i));
                    }
                    linhas.add(linha);
                }
            }
        }
        return new ResultadoRelatorio(colunas, linhas);
    }

    private void definirData(PreparedStatement comando, int indice, Date data) throws SQLException {
        if (data == null) {
            comando.setNull(indice, Types.DATE);
        } else {
            comando.setDate(indice, data);
        }
    }
}
