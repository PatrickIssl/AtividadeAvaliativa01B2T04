package fag.objetos;

public class Filme {
	private String titulo;
	private double avaliacao;
	
	public Filme () {}
	
	public Filme (String titulo, double avaliacao) {
		SetTitulo(titulo);
		SetAvaliacao(avaliacao);
	}
	
	public String GetTitulo() {
		return this.titulo;
	}
	public void SetTitulo(String titulo) {
		if(!titulo.isBlank()) {
			this.titulo = titulo;
		}
	}
	
	public double GetAvalicao() {
		return this.avaliacao;
	}
	public void SetAvaliacao(double avalicao) {
		if (avalicao > 0 && avalicao <= 5) {
			this.avaliacao = avalicao;
		}
	}
	
	public void Exibir() {
		System.out.println("Filme: " + this.titulo + " | Avaliação: " + this.avaliacao);
	}
}
