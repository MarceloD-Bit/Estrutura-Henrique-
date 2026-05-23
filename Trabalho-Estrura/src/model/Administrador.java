package model;

public class Administrador extends Usuario{

    public Administrador(int id, String username, String senha) {
        super(id, username, senha);
    }

    @Override
    public boolean ehAdministrador() {
        return true;
    }
}

