package fag.objetos;

public class ProdutoEstoque {

	private String nome;
	private int quantidade;
	
	// CONSTRUTOR
	public ProdutoEstoque(String nome, int quantidade) {
		setNome(nome);
		setQuantidade(quantidade);
	}

	// GETTERS E SETTERS
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		if (nome != null && !nome.isBlank()) {
			this.nome = nome;
		}
	}

	public int getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(int quantidade) {
		if (quantidade >= 0) {
			this.quantidade = quantidade;
		}
	}

	// METODOS
	public void adicionarEstoque(int qtd) {
		if (qtd > 0) {
			this.quantidade += qtd;
		}
	}
	
	public void removerEstoque(int qtd) {
		if (qtd > this.quantidade) {
			throw new IllegalArgumentException("Não pode remover mais do que tem no estoque");
		}
		if (qtd > 0) {
			this.quantidade -= qtd;
		}
	}
		
}
