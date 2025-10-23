package atividade;

public class Musica {
	private String titulo;
	private int duracaoSegundos;

	public String getTitulo() {
		return titulo;
	}

	public int getDuracaoSegundos() {
		return duracaoSegundos;
	}

	public void setTitulo(String titulo) {
		if ( !titulo.trim().isEmpty() || titulo != null ) {
			this.titulo = titulo;
		} 
	}

	public void setDuracaoSegundos(int duracaoSegundos) {
		if (duracaoSegundos > 0) {
			this.duracaoSegundos = duracaoSegundos;
		}
	}

	public String formatarDuracao() {
		int minutos = this.duracaoSegundos / 60;
		int segundos = this.duracaoSegundos % 60;
		return String.format("%02d:%02d", minutos, segundos);
	}
}