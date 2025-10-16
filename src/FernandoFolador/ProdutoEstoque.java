package FernandoFolador;

public class ProdutoEstoque {

	 private String nome;
	    private int quantidade;

	    public ProdutoEstoque(String nome, int quantidade) {
	        setNome(nome);
	        setQuantidade(quantidade);
	    }

	    public void adicionarEstoque(int qtd) {
	        if (qtd > 0) quantidade += qtd;
	    }

	    public void removerEstoque(int qtd) {
	        if (qtd > 0 && quantidade - qtd >= 0) quantidade -= qtd;
	    }

	    public void setNome(String nome) {
	        if (nome != null && !nome.isEmpty()) this.nome = nome;
	    }

	    public void setQuantidade(int quantidade) {
	        if (quantidade >= 0) this.quantidade = quantidade;
	    }

	    public int getQuantidade() {
	        return quantidade;
	    }
}
