package fag.objetos;

public class ProdutoEstoque {
	private String nome;
    private int quantidade;


    public ProdutoEstoque(String nome, int quantidade) {
        setNome(nome);
        setQuantidade(quantidade);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome != null && !nome.isBlank()) {
            this.nome = nome;} 
        else {
            System.out.printf("Nome do produto inválido!"); }
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade >= 0) {
            this.quantidade = quantidade; } 
        else {
            System.out.printf("Quantidade inválida!"); }
    }

    public void adicionarEstoque(int qtd) {
        if (qtd > 0) {
            this.quantidade += qtd; } 
        else {
            System.out.printf("Quantidade adicionada inválida!"); }
    }

    public void removerEstoque(int qtd) {
        if (qtd <= 0) {
            System.out.printf("Quantidade removida inválida!");
            return; }
        if (qtd > this.quantidade) {
            System.out.printf("Remoção maior que o estoque. Removendo todo o estoque disponível");
            this.quantidade = 0; } 
        else {
            this.quantidade -= qtd; }
    }

    public void exibir() {
        System.out.printf("Produto: %s \nQuantidade em estoque: %d", nome, quantidade);
    }
}
