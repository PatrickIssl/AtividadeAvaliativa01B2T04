package fag.objetos;

public class Musica {
	private String titulo;
	private int duracaoSegundos;

	public Musica() {
	}

	public Musica(String titulo, int duracaoSegundos) {
		setTitulo(titulo);
		setDuracaoSegundos(duracaoSegundos);
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		if (titulo == null || titulo.isBlank()) {
			System.out.println("Erro: o título da música não pode ser vazio ou em branco.");
		} else {
			this.titulo = titulo;
		}
	}

	public int getDuracaoSegundos() {
		return duracaoSegundos;
	}

	public void setDuracaoSegundos(int duracaoSegundos) {
		if (duracaoSegundos <= 0) {
			System.out.println("Erro: a duração deve ser maior que 0 segundos.");
		} else {
			this.duracaoSegundos = duracaoSegundos;
		}
	}

	public String formatarDuracao() {
		int minutos = duracaoSegundos / 60;
		int segundos = duracaoSegundos % 60;
		return String.format("%02d:%02d", minutos, segundos);
	}
}
