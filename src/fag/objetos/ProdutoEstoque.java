package fag.objetos;

public class ProdutoEstoque {
	private String nome;
	private int quantidade;

	public ProdutoEstoque() {
	}

	public ProdutoEstoque(String nome, int quantidade) {
		setNome(nome);
		setQuantidade(quantidade);
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		if (nome == null || nome.isBlank()) {
			System.out.println("Erro: o nome do produto não pode ser vazio ou em branco.");
		} else {
			this.nome = nome;
		}
	}

	public int getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(int quantidade) {
		if (quantidade < 0) {
			System.out.println("Erro: a quantidade não pode ser negativa.");
		} else {
			this.quantidade = quantidade;
		}
	}

	public void adicionarEstoque(int qtd) {
		if (qtd > 0) {
			quantidade += qtd;
			System.out.println(qtd + " unidades adicionadas ao estoque.");
		} else {
			System.out.println("Erro: a quantidade a adicionar deve ser positiva.");
		}
	}

	public void removerEstoque(int qtd) {
		if (qtd <= 0) {
			System.out.println("Erro: a quantidade a remover deve ser positiva.");
		} else if (qtd > quantidade) {
			System.out.println("Erro: não há estoque suficiente para remover " + qtd + " unidades.");
		} else {
			quantidade -= qtd;
			System.out.println(qtd + " unidades removidas do estoque.");
		}
	}
}
