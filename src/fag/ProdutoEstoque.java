package fag;

public class ProdutoEstoque {
	private String nome;
    private int quantidade;

    public ProdutoEstoque(String nome, int quantidade) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ser vazio.");
        }
        if (quantidade < 0) {
            throw new IllegalArgumentException("A quantidade não pode ser negativa.");
        }
        this.nome = nome;
        this.quantidade = quantidade;
    }

    public void adicionarEstoque(int qtd) {
        if (qtd <= 0) {
            throw new IllegalArgumentException("A quantidade adicionada deve ser maior que zero.");
        }
        quantidade += qtd;
    }

    public void removerEstoque(int qtd) {
        if (qtd <= 0) {
            throw new IllegalArgumentException("A quantidade removida deve ser maior que zero.");
        }
        if (quantidade - qtd < 0) {
            throw new IllegalArgumentException("Não é possível remover mais do que há em estoque.");
        }
        quantidade -= qtd;
    }

    public int getQuantidade() {
        return quantidade;
    }

}
