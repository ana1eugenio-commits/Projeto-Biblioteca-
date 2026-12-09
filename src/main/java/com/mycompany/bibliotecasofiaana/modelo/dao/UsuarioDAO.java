package com.mycompany.bibliotecasofiaana.modelo.dao;

import com.mycompany.bibliotecasofiaana.modelo.entidade.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.mindrot.jbcrypt.BCrypt;

/**
 * Operações de banco relacionadas à tabela usuario.
 */
public class UsuarioDAO {

    /** Guarda a última mensagem de erro do banco para mostrar na tela. */
    private String ultimoErro;

    public String getUltimoErro() {
        return ultimoErro;
    }

    /** Cria a tabela usuario automaticamente caso ela ainda não exista no banco. */
    private void garantirTabela(Connection con) throws SQLException {
        try (PreparedStatement st = con.prepareStatement(
                "CREATE TABLE IF NOT EXISTS usuario ("
                + " id INT AUTO_INCREMENT PRIMARY KEY,"
                + " nomeusuario VARCHAR(255) NOT NULL UNIQUE,"
                + " senhahash VARCHAR(60) NOT NULL,"
                + " email VARCHAR(255))")) {
            st.executeUpdate();
        }
    }

    private Usuario mapear(ResultSet rs) throws SQLException {
        return new Usuario(rs.getInt("id"), rs.getString("nomeusuario"),
                rs.getString("senhahash"), rs.getString("email"));
    }

    private Usuario buscarUm(String sql, Object valor) {
        try (Connection con = ConnectionFactory.getInstance().getConnection()) {
            garantirTabela(con);
            try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setObject(1, valor);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Usuario buscarUsuarioPorNomeUsuario(String nomeUsuario) {
        return buscarUm("SELECT id, nomeusuario, senhahash, email FROM usuario WHERE nomeusuario = ?", nomeUsuario);
    }

    public Usuario buscarUsuarioPorEmail(String email) {
        return buscarUm("SELECT id, nomeusuario, senhahash, email FROM usuario WHERE email = ?", email);
    }

    public Usuario buscarUsuarioPorId(int id) {
        return buscarUm("SELECT id, nomeusuario, senhahash, email FROM usuario WHERE id = ?", id);
    }

    /**
     * Cadastra o usuário. A senha digitada é transformada em hash BCrypt
     * (com "salt" aleatório) antes de ser salva.
     * @return true se cadastrou, false se deu erro (ex.: usuário já existe)
     */
    public boolean registrarUsuario(String nomeUsuario, String senhaSimples, String email) {
        String hashDeSenha = BCrypt.hashpw(senhaSimples, BCrypt.gensalt());
        String sql = "INSERT INTO usuario (nomeusuario, senhahash, email) VALUES (?, ?, ?)";
        ultimoErro = null;
        try (Connection con = ConnectionFactory.getInstance().getConnection()) {
            garantirTabela(con);
            try (PreparedStatement stmt = con.prepareStatement(sql)) {
                stmt.setString(1, nomeUsuario);
                stmt.setString(2, hashDeSenha);
                stmt.setString(3, (email == null || email.isBlank()) ? null : email.trim());
                return stmt.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            ultimoErro = e.getMessage();
            return false;
        }
    }

    /**
     * Atualiza a senha do usuário gerando um NOVO hash BCrypt.
     */
    public boolean atualizarSenha(int idUsuario, String novaSenhaSimples) {
        String novoHash = BCrypt.hashpw(novaSenhaSimples, BCrypt.gensalt());
        String sql = "UPDATE usuario SET senhahash = ? WHERE id = ?";
        try (Connection con = ConnectionFactory.getInstance().getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, novoHash);
            stmt.setInt(2, idUsuario);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
