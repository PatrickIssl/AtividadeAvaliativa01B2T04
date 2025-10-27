package atividade;

public class Musica {
	private String titulo;
	private int duracao;
	
	public Musica(String titulo, int duracao) {
		this.titulo = titulo;
		this.duracao = duracao;
	}
	public String Titulo() {
		return this.titulo;	
	}
	public int Duracao() {
		return this.duracao=duracao;		
	}
	public void Titulo(String Titulo) {
	if(titulo!=null && titulo.isBlank()) {
		this.titulo = titulo;
		}
	else {
		System.out.println("Não é possivel ter um titulo em branco");
		}
	}
	public void Duracao(int duracao) {
		if (duracao > 0 ) {
			this.duracao = duracao;
		}
		else {
			System.out.println("Não é possivel ter uma musica com 0 segundos");
		}
	}
	public double formatarDuracao() {
		double converter = duracao / 60;
		return duracao;
	}
}
