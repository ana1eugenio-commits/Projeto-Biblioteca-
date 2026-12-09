package com.mycompany.bibliotecasofiaana.modelo.entidade;

/**
 * Representa um usuário do sistema.
 * A senha NUNCA é guardada em texto puro: apenas o hash BCrypt (senhaHash).
 */
public class Usuario {

    private int id;
    private String nomeUsuario;
    private String senhaHash;
    private String email;

    public Usuario() {
    }

    public Usuario(int id, String nomeUsuario, String senhaHash, String email) {
        this.id = id;
        this.nomeUsuario = nomeUsuario;
        this.senhaHash = senhaHash;
        this.email = email;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNomeUsuario() { return nomeUsuario; }
    public void setNomeUsuario(String nomeUsuario) { this.nomeUsuario = nomeUsuario; }

    public String getSenhaHash() { return senhaHash; }
    public void setSenhaHash(String senhaHash) { this.senhaHash = senhaHash; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
