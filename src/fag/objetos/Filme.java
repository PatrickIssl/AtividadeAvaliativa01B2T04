package fag.objetos;

public class Filme {
	private String titulo;
	private double avaliacao;
	
	public Filme() {
		
	}
	public Filme(String titulo) {
		setTitulo(titulo);
		avaliacao = 0;
	}
	public String getTitulo() {
		return this.titulo;
	}
	public void setTitulo(String titulo) {
		if(titulo != null && !titulo.isBlank()) {
			this.titulo = titulo;
		}
	}
	public double getAvaliacao() {
		return this.avaliacao;
	}
	public void setAvaliacao(double avaliacao) {
		if(avaliacao >= 0 && avaliacao <= 5) {
			this.avaliacao = avaliacao;
		}
	}
	public void exibir(String titulo, double avaliacao){
		System.out.printf("Filme: %s | Avaliação: %.2f ⭐\n",titulo,avaliacao);
	}
}
