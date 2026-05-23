package controller;
import model.*;
import estruturas.*;


public class SistemaController {

    private ListaUsuarios listaUsuarios;
    private FilaAtendimento filaAtendimento;
    private Usuario usuarioLogado;
    private int proximoIdPessoa = 1;
    private int proximoIdUsuario = 3;

    public SistemaController() {
        listaUsuarios = new ListaUsuarios();
        filaAtendimento = new FilaAtendimento();
        usuarioLogado = null;
        inicializarUsuarios();
    }

    private void inicializarUsuarios() {
        listaUsuarios.inserir(new Administrador(1, "admin", "admin123"));
        listaUsuarios.inserir(new Consultor(2, "user", "user123"));
    }

    public boolean tentarLogin(String username, String senha) {
        usuarioLogado = listaUsuarios.buscarPorLogin(username, senha);
        return usuarioLogado != null;
    }

    public void deslogar() { usuarioLogado = null; }
    public Usuario getUsuarioLogado() { return usuarioLogado; }

    public boolean cadastrarPessoaNaFila(String nome, String telefone, String email) {
        if (usuarioLogado != null && usuarioLogado.ehAdministrador()) {
            Pessoa p = new Pessoa(proximoIdPessoa++, nome, telefone, email);
            filaAtendimento.enfileirar(p);
            return true;
        }
        return false;
    }

    public Pessoa atenderProximo() {
        if (usuarioLogado != null && usuarioLogado.ehAdministrador()) {
            return filaAtendimento.desenfileirar();
        }
        return null;
    }

    public String visualizarFila() { return filaAtendimento.obterFilaComoTexto(); }
    public boolean cadastrarUsuario(String username, String senha, boolean administrador) {

        if (usuarioLogado == null || !usuarioLogado.ehAdministrador()) {
            return false;
        }

        Usuario novoUsuario;

        if (administrador) {
            novoUsuario = new Administrador(proximoIdUsuario++, username, senha);
        } else {
            novoUsuario = new Consultor(proximoIdUsuario++, username, senha);
        }

        listaUsuarios.inserir(novoUsuario);

        return true;
    }
    public String visualizarUsuarios() {
        return listaUsuarios.listarUsuarios();
    }
    public boolean removerPessoaDaFila(int id) {

        if (usuarioLogado != null &&
                usuarioLogado.ehAdministrador()) {

            return filaAtendimento.removerPorId(id);
        }

        return false;
    }
}

