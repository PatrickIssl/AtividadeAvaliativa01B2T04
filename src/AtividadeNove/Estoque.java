package AtividadeNove;

public class Estoque {
    private String nome;
    private int quantidade;


    public Estoque(String nome, int quantidade) {
        this.nome = nome;
        if(quantidade > 0) {
            this.quantidade = quantidade;
        }
    }

    public String pegaNome() {
        return nome;
    }

    public void botaNome(String nome) {
        if(nome != null && !nome.trim().isEmpty()) {
            this.nome = nome;
        }
    }

    public void colocaMais(int qtd) {
        if(qtd > 0) {
            quantidade += qtd;
        }
    }

    public void RemoveEstoque(int qtd) {
        if(qtd > 0 && quantidade >= qtd) {
            quantidade -= qtd;
        } else {
            System.out.println("Não tem como tirar isso não");
        }
    }

    public int verQuantidade() {
        return quantidade;
    }
}

