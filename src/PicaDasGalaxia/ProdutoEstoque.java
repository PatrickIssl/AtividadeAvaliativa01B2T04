package PicaDasGalaxia;

public class ProdutoEstoque {
    private String nome;
    private int quantidade;

    public ProdutoEstoque(String nome, int quantidade) {
        this.setNome(nome);
        this.setQuantidade(quantidade);
    }

    private void setNome(String nome) {
        if (!nome.isBlank()) {
            this.nome = nome;
        }
    }

    private void setQuantidade(int quantidade) {
        if (quantidade >= 0) {
            this.quantidade = quantidade;
        }
    }

    public String consultarNome() {
        return this.nome;
    }

    public int consultarQuantidade() {
        return this.quantidade;
    }

    public void adicionarEstoque(int qtd) {
        if (qtd > 0) {
            this.quantidade += qtd;
        }
    }

    public void removerEstoque(int qtd) {
        if (qtd > 0 && this.quantidade - qtd >= 0) {
            this.quantidade -= qtd;
        }
    }
}