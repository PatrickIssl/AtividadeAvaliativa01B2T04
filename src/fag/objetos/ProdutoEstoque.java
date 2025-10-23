package fag.objetos;

public class ProdutoEstoque {
    private String nome;
    private int qntd;

    public ProdutoEstoque(String nome, int quantidade) {
        if (nome != null && !nome.isBlank()) {
            this.nome = nome;
        } else {
            System.out.println("Nome inválido");
        }
        if (quantidade >= 0) {
            this.qntd = quantidade;
        } else {
            System.out.println("Quantidade inválida");
        }
    }
    public void adicionarEstoque(int qtd) {
        if (qtd > 0) {
            qntd += qtd;
        } else {
            System.out.println("Quantidade para adicionar deve ser positiva.");
        }
    }
    public void removerEstoque(int qtd) {
        if (qtd > 0 && qtd <= qntd) {
            qntd -= qtd;
        } else {
            System.out.println("Quantidade inválida para remoção.");
        }
    }
    public int getQuantidade() {
        return qntd;
    }
    public String getNome() {
        return nome;
    }
}