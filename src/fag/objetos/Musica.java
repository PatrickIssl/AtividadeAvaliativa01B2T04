package fag.objetos;

public class Musica {
	private String titulo;
	private int duracaoSegundos ;
	
	public Musica(String titulo, int segundos) {
		setTitulo(titulo);
		setSegundos(segundos);
	}
	
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		if (!titulo.isBlank()) {
			this.titulo = titulo;
		}
	}
	public int getSegundos() {
		return duracaoSegundos ;
	}
	public void setSegundos(int segundos) {
		if (segundos > 0) {
			this.duracaoSegundos  = segundos;
		}
	}
	
	public String formatarDuracao() {
		int minutos = duracaoSegundos / 60;
        int segundos = duracaoSegundos % 60;
        return minutos + ":" + segundos;
	}
}
