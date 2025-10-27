package conta;

public class Filme {
	private String titulo;
	private double avaliacao;
	
	public Filme() {}
	public Filme (String titulo, double avaliacao) {
		setTitulo(titulo);
		setAvaliacao(avaliacao);
	}
	public void setTitulo (String titulo) {
		if (titulo == null) {
			System.out.println("O título não pode ser vazio.");
		} else {
			this.titulo = titulo;
		}
	}
	public String getTitulo() {
		return titulo;
	}
	public void setAvaliacao(double avaliacao) {
		if (avaliacao < 0 || avaliacao > 5) {
			System.out.println("A avaliacao deve estar entre 0 e 5.");
		} else {
			this.avaliacao = avaliacao;
		}
	}
	public double getAvaliacao() {
		return avaliacao;
	}
	public void exibir() {
		System.out.println("Filme: " + titulo + " | Avaliação: ");
	}
}
