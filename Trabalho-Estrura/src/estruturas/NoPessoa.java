package estruturas;
import model.Pessoa;

public class NoPessoa {
    private Pessoa pessoa;
    private NoPessoa proximo;

    public NoPessoa(Pessoa pessoa) {
        this.pessoa = pessoa;
        this.proximo = null;
    }

    public Pessoa getPessoa() { return pessoa; }
    public NoPessoa getProximo() { return proximo; }
    public void setProximo(NoPessoa proximo) { this.proximo = proximo; }
}

