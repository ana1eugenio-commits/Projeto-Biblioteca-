package com.mycompany.bibliotecasofiaana.modelo.dao;

import java.security.SecureRandom;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Base64;

/**
 * Controla os tokens de recuperação de senha (tabela token_recuperacao).
 * - O token é aleatório (SecureRandom) e único.
 * - Possui prazo de validade (MINUTOS_VALIDADE).
 * - Depois de usado é marcado como usado = 1 e não serve mais.
 */
public class TokenRecuperacaoDAO {

    public static final int MINUTOS_VALIDADE = 30;
    private static final SecureRandom RANDOM = new SecureRandom();
    private String ultimoErro;

    public String getUltimoErro() {
        return ultimoErro;
    }

    /** Cria a tabela token_recuperacao automaticamente caso ela ainda não exista. */
    private void garantirTabela(Connection con) throws SQLException {
        try (PreparedStatement st = con.prepareStatement(
                "CREATE TABLE IF NOT EXISTS token_recuperacao ("
                + " id INT AUTO_INCREMENT PRIMARY KEY,"
                + " usuario_id INT NOT NULL,"
                + " token VARCHAR(100) NOT NULL UNIQUE,"
                + " expiracao DATETIME NOT NULL,"
                + " usado TINYINT(1) NOT NULL DEFAULT 0)")) {
            st.executeUpdate();
        }
    }

    /** Gera um token novo para o usuário e grava no banco. Retorna o token. */
    public String gerarToken(int idUsuario) {
        byte[] bytes = new byte[32];
        RANDOM.nextBytes(bytes);
        String token = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);

        ultimoErro = null;
        try (Connection con = ConnectionFactory.getInstance().getConnection()) {
            garantirTabela(con);
            // invalida tokens anteriores ainda não usados desse usuário
            try (PreparedStatement st = con.prepareStatement(
                    "UPDATE token_recuperacao SET usado = 1 WHERE usuario_id = ? AND usado = 0")) {
                st.setInt(1, idUsuario);
                st.executeUpdate();
            }
            try (PreparedStatement st = con.prepareStatement(
                    "INSERT INTO token_recuperacao (usuario_id, token, expiracao, usado) VALUES (?, ?, ?, 0)")) {
                st.setInt(1, idUsuario);
                st.setString(2, token);
                st.setTimestamp(3, Timestamp.valueOf(LocalDateTime.now().plusMinutes(MINUTOS_VALIDADE)));
                st.executeUpdate();
            }
            return token;
        } catch (Exception e) {
            e.printStackTrace();
            ultimoErro = e.getMessage();
            return null;
        }
    }

    /**
     * Retorna o id do usuário dono do token se ele for válido
     * (existe, não foi usado e não expirou). Caso contrário retorna -1.
     */
    public int validarToken(String token) {
        if (token == null || token.isBlank()) {
            return -1;
        }
        String sql = "SELECT usuario_id FROM token_recuperacao WHERE token = ? AND usado = 0 AND expiracao > ?";
        try (Connection con = ConnectionFactory.getInstance().getConnection();
             PreparedStatement st = con.prepareStatement(sql)) {
            st.setString(1, token);
            st.setTimestamp(2, Timestamp.valueOf(LocalDateTime.now()));
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("usuario_id");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    /** Marca o token como usado para que não possa ser reutilizado. */
    public void invalidarToken(String token) {
        try (Connection con = ConnectionFactory.getInstance().getConnection();
             PreparedStatement st = con.prepareStatement("UPDATE token_recuperacao SET usado = 1 WHERE token = ?")) {
            st.setString(1, token);
            st.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
