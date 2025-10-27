package atividade;

public class produto {
	private String nome;
	private int quantidade;
	
	public produto(String nome, int quantidade) {
		this.nome = nome;
		this.quantidade = quantidade;
	}
	public String getNome() {
		return this.nome;
	}
	public int getQuantidade() {
		return this.quantidade;
	}
	
	public void nome(String nome) {
		if(nome!=null && !nome.isBlank()) {
			this.nome = nome;
		}
		else {
			System.out.println("O nome não pode estar em branco");
		}
	}
	public void quantidade(int quantidade) {
		if (quantidade > 0 ) {
			this.quantidade = quantidade;
		}
		else {
			System.out.println("A qauntidade não pode ser negativa");
		}
	}
	public void outronome(String outronome) {
		if(outronome!=null && !outronome.isBlank()) {
			this.nome = outronome;
		}
		else {
			System.out.println("O nome não pode estar em branco");
		}
	}
	public void adicionarEstoque(int quantidade) {
		if (quantidade > 0) {
			this.quantidade += quantidade;
			return;
		}
		else {
			System.out.println("A qauntidade não pode ser negativa");
		}
	}
	public void removerEstoque(int quantidade) {
		if (!(this.quantidade - quantidade < 0)) {
			this.quantidade -= quantidade;
			return;
		}
		else {
			System.out.println("A qauntidade não pode ser negativa");
		}
	}
}
