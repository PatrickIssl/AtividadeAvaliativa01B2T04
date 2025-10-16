package fag.objetos;

public class Musica {

	private String titulo;
	private double duracaoSegundos;
	
	// CONSTRUTORES
	public Musica(String titulo, double duracaoSegundos) {
		setTitulo(titulo);
		setDuracaoSegundos(duracaoSegundos);
	}
	
	// GETTERS E SETTERS
	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		if (titulo != null && !titulo.isBlank()) {
			this.titulo = titulo;
		}
	}

	public double getDuracaoSegundos() {
		return duracaoSegundos;
	}

	public void setDuracaoSegundos(double duracaoSegundos) {
		if (duracaoSegundos > 0) {
			this.duracaoSegundos = duracaoSegundos;
		}
	}
	
	// METODOS
	
	public String formatarDuracao() {
		int minutos = (int) (duracaoSegundos / 60);
		int segundos = (int) (duracaoSegundos % 60);
		return String.format("%02d:%02d", minutos, segundos);
	}
	
	

	
	
	
}
