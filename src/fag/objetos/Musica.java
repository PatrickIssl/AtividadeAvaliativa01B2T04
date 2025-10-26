package fag.objetos;

public class Musica {
	private String titulo;
	private int duracaoSegundos;
	
	public Musica() {
		
	}
	public Musica(String titulo, int duracaoSegundos) {
		setTitutlo(titulo);
		setDuracaoSegundos(duracaoSegundos);
	}
	
	public String getTitulo() {
		return titulo;
	}
	public void setTitutlo(String titulo) {
		if(titulo != null && !titulo.isBlank()) {
			this.titulo = titulo;
		}
	}
	public int getDuracaoSegundos() {
		return duracaoSegundos;
	}
	public void setDuracaoSegundos(int duracaoSegundos) {
		if(duracaoSegundos > 0) {
			this.duracaoSegundos = duracaoSegundos;
		}
	}
	public void formatarDuracao() {
		int minutos = duracaoSegundos / 60;
		int segundos = duracaoSegundos % 60;
		System.out.println(String.format("Duração formatada: %d:%02d",minutos,segundos));
	}
	
	
}
