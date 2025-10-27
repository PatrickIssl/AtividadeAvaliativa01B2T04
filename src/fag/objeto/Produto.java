package fag.objeto;

public class Produto {
    private String nome;
    private int quantidade;

    public Produto(String nome, int quantidade) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do produto não pode ser vazio.");
        }
        if (quantidade < 0) {
            throw new IllegalArgumentException("A quantidade inicial não pode ser negativa.");
        }
        this.nome = nome;
        this.quantidade = quantidade;
    }

    public void adicionarEstoque(int qtd) {
        if (qtd < 0) {
            throw new IllegalArgumentException("A quantidade a ser adicionada deve ser não-negativa.");
        }
        this.quantidade += qtd;
        System.out.println("Estoque de " + this.nome + " atualizado: +" + qtd);
    }

    public boolean removerEstoque(int qtd) {
        if (qtd < 0) {
            throw new IllegalArgumentException("A quantidade a ser removida deve ser não-negativa.");
        }
        if (this.quantidade - qtd >= 0) {
            this.quantidade -= qtd;
            System.out.println("Estoque de " + this.nome + " atualizado: -" + qtd);
            return true; 
        } else {
            System.out.println("ERRO: Não é possível remover " + qtd + " de " + this.nome + ". Estoque atual: " + this.quantidade);
            return false;
        }
    }

    public int getQuantidade() {
        return this.quantidade;
    }

    public String getNome() {
        return this.nome;
    }
}