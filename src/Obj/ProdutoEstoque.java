package Obj;

public class ProdutoEstoque {
    private String nome;
    private int quantidade;

    public ProdutoEstoque(String nome, int quantidade) {
        setNome(nome);
        setQuantidade(quantidade);
    }

    public String getNome() { return nome; }

    public void setNome(String nome) {
        if (nome == null || nome.isEmpty())
            System.out.println("Nome inválido.");
        else this.nome = nome;
    }

    public int getQuantidade() { return quantidade; }

    public void setQuantidade(int quantidade) {
        if (quantidade < 0)
            System.out.println("Quantidade inválida.");
        else this.quantidade = quantidade;
    }

    public void adicionarEstoque(int qtd) {
        if (qtd > 0) quantidade += qtd;
    }

    public void removerEstoque(int qtd) {
        if (qtd > 0 && quantidade >= qtd) quantidade -= qtd;
        else System.out.println("Remoção inválida.");
    }
}
