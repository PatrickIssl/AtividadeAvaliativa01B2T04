package conta;

public class ProdutoEstoque {
	private String nome;
	private int quantidade;
	public ProdutoEstoque(String nome, int quantidade) {
		setNome(nome);
		setQuantidade(quantidade);
	}
	public void setNome (String nome) {
		if (nome == null) {
			System.out.println("O nome não pode ser vazio.");
		} else {
			this.nome = nome;
		}
	}
	public void setQuantidade(int quantidade) {
		if (quantidade < 0) {
			System.out.println("A quantidsde não pode ser negativa.");
		} else {
			this.quantidade = quantidade;
		}
	}
	public void adicionarEstoque(int qtd) {
		if (qtd <= 0) {
			System.out.println("A quantidade adicionada deve ser positiva.");
		} else {
			quantidade += qtd;
		}
	}
	public void removerEstoque(int qtd) {
		if(qtd <=0) {
			System.out.println("A quantidade removida deve ser positiva.");
		} else if (qtd > quantidade) {
			System.out.println("Não é possível remover mais do que há em estoque.");
		} else {
			quantidade -= qtd;
		}
	}
	public int getQuantidade() {
		return quantidade;
	}
}
