package Objetos;

public class ProdutoEstoque {
    private String nome;
    private int quantidade;

    public ProdutoEstoque(String nome, int quantidade) {
        setNome(nome);
        setQuantidade(quantidade);
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("Nome inválido!");
        } else {
            this.nome = nome;
        }
    }

    public void setQuantidade(int quantidade) {
        if (quantidade >= 0) {
            this.quantidade = quantidade;
        } else {
            System.out.println("Quantidade inválida!");
        }
    }

    public void adicionarEstoque(int qtd) {
        if (qtd > 0) {
            quantidade += qtd;
        } else {
            System.out.println("Quantidade para adicionar inválida!");
        }
    }

    public void removerEstoque(int qtd) {
        if (qtd > 0 && quantidade - qtd >= 0) {
            quantidade -= qtd;
        } else {
            System.out.println("Remoção inválida!");
        }
    }

    public String getNome() {
        return nome;
    }

    public int getQuantidade() {
        return quantidade;
    }

   
    public String toString() {
        return "Produto: " + nome + " | Quantidade: " + quantidade;
    }
}
