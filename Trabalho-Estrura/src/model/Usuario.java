package model;

public class Usuario {
    private int id;
    private String username;
    private String senha;

    public Usuario(int id, String username, String senha) {
        this.id = id;
        this.username = username;
        this.senha = senha;
    }

    public boolean fazerLogin(String username, String senha) {
        return this.username.equals(username) &&
                this.senha.equals(senha);
    }

    public boolean ehAdministrador() {
        return false;
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getSenha() {
        return senha;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}

