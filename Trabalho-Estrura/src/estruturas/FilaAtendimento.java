package estruturas;
import model.Pessoa;

public class FilaAtendimento {

    private NoPessoa primeiro;
    private NoPessoa ultimo;

    public FilaAtendimento() {
        this.primeiro = null;
        this.ultimo = null;
    }

    public void enfileirar(Pessoa novaPessoa) {
        NoPessoa novoNo = new NoPessoa(novaPessoa);
        if (primeiro == null) {
            primeiro = novoNo;
            ultimo = novoNo;
        } else {
            ultimo.setProximo(novoNo);
            ultimo = novoNo;
        }
    }

    public Pessoa desenfileirar() {
        if (primeiro == null) return null;

        Pessoa pessoaAtendida = primeiro.getPessoa();
        primeiro = primeiro.getProximo();

        if (primeiro == null) {
            ultimo = null;
        }
        return pessoaAtendida;
    }

    public String obterFilaComoTexto() {
        if (primeiro == null) return "A fila está vazia.";

        StringBuilder sb = new StringBuilder();
        NoPessoa atual = primeiro;
        int posicao = 1;
        while (atual != null) {
            sb.append(posicao).append("º - ID: ").append(atual.getPessoa().getId())
                    .append(" | Nome: ")
                    .append(atual.getPessoa().getNome())
                    .append(" | Telefone: ")
                    .append(atual.getPessoa().getTelefone())
                    .append(" | Email: ")
                    .append(atual.getPessoa().getEmail()).append("\n");
            atual = atual.getProximo();
            posicao++;
        }
        return sb.toString();
    }
    public boolean removerPorId(int id) {

        if (primeiro == null) {
            return false;
        }


        if (primeiro.getPessoa().getId() == id) {

            primeiro = primeiro.getProximo();

            if (primeiro == null) {
                ultimo = null;
            }

            return true;
        }

        NoPessoa atual = primeiro;

        while (atual.getProximo() != null) {

            if (atual.getProximo().getPessoa().getId() == id) {

                atual.setProximo(atual.getProximo().getProximo());

                if (atual.getProximo() == null) {
                    ultimo = atual;
                }

                return true;
            }

            atual = atual.getProximo();
        }

        return false;
    }
}

