package atividade;

public class Filme {
	private String titulo;
	private double avaliacao;
	
	public Filme() {
		
	}
	
	public Filme(String titulo, double avaliacao) {
		setTitulo(titulo);
		setAvaliacao(avaliacao);
	}
	public String getTitulo() {
		return titulo;
	}
	public double getAvaliacao() {
		return avaliacao;
	}
	
	public void setTitulo(String titulo) {
		if (!titulo.isBlank()) {
			this.titulo = titulo;
		}
	}
	public void setAvaliacao(double avaliacao) {
	    if (avaliacao > 0 && avaliacao <= 5) {
	        this.avaliacao = avaliacao;
	    }
	}
		
	public void mostrar() {
		System.out.println("O filme: " + this.titulo + " Recebeu a avaliação de: " + this.avaliacao + "estrelas" );
	}
}
