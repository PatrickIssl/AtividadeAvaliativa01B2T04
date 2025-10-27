package trabaioTop;

public class ProdutoEstoque {
    private String nome;
    private int quantidade;

    public ProdutoEstoque(String nome, int quantidade) {
        setNome(nome);
        setQuantidade(quantidade);
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty())
            throw new IllegalArgumentException("Nome não pode ser vazio.");
        this.nome = nome;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade < 0)
            throw new IllegalArgumentException("Quantidade não pode ser negativa.");
        this.quantidade = quantidade;
    }

    public void adicionarEstoque(int qtd) {
        if (qtd < 0)
            throw new IllegalArgumentException("Quantidade inválida.");
        quantidade += qtd;
    }

    public void removerEstoque(int qtd) {
        if (qtd < 0 || qtd > quantidade)
            throw new IllegalArgumentException("Remoção inválida.");
        quantidade -= qtd;
    }

    public int getQuantidade() { return quantidade; }
    public String getNome() { return nome; }
}
