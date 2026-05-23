package estruturas;
import model.Usuario;

public class ListaUsuarios {
    private NoUsuario inicio;

    public ListaUsuarios() {
        this.inicio = null;
    }

    public void inserir(Usuario novoUsuario) {
        NoUsuario novoNo = new NoUsuario(novoUsuario);
        if (inicio == null) {
            inicio = novoNo;
        } else {
            NoUsuario atual = inicio;
            while (atual.getProximo() != null) {
                atual = atual.getProximo();
            }
            atual.setProximo(novoNo);
        }
    }

    public Usuario buscarPorLogin(String username, String senha) {
        NoUsuario atual = inicio;
        while (atual != null) {
            if (atual.getUsuario().fazerLogin(username, senha)) {
                return atual.getUsuario();
            }
            atual = atual.getProximo();
        }
        return null;
    }
    public String listarUsuarios() {
        if (inicio == null) {
            return "Nenhum usuário cadastrado.";
        }

        StringBuilder sb = new StringBuilder();

        NoUsuario atual = inicio;

        while (atual != null) {

            Usuario u = atual.getUsuario();

            String tipo;

            if (u.ehAdministrador()) {
                tipo = "Administrador";
            } else {
                tipo = "Consultor";
            }

            sb.append("ID: ")
                    .append(u.getId())
                    .append(" | Usuário: ")
                    .append(u.getUsername())
                    .append(" | Tipo: ")
                    .append(tipo)
                    .append("\n");

            atual = atual.getProximo();
        }

        return sb.toString();
    }
}

