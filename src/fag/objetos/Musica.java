package fag.objetos;

public class Musica {
	private String titulo;
	private int duracaoSegundos;

	public Musica(String titulo, int duracaoSegundos) {
		setTitulo(titulo);
		setDuracaoSegundos(duracaoSegundos);
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		if (titulo != null && !titulo.isBlank()) {
			this.titulo = titulo; } 
		else {
			System.out.printf("\nTítulo inválido!");
		}
	}

	public int getDuracaoSegundos() {
		return duracaoSegundos;
	}

	public void setDuracaoSegundos(int duracaoSegundos) {
		if (duracaoSegundos > 0) {
			this.duracaoSegundos = duracaoSegundos; } 
		else {
			System.out.printf("\nDuração inválida!");
		}
	}

	public String formatarDuracao() {
		int minutos = duracaoSegundos / 60;
		int segundos = duracaoSegundos % 60;
		String duracao;
		if (minutos < 10 && segundos < 10) {
			duracao = "0" + minutos + ":0" + segundos; } 
		else if (minutos < 10) {
			duracao = "0" + minutos + ":" + segundos; } 
		else if (segundos < 10) {
			duracao = minutos + ":0" + segundos; } 
		else {
			duracao = minutos + ":" + segundos; }
		
		return duracao;
	}

	public void exibir() {
		System.out.printf("\nMúsica: %s \nDuração: %s", titulo, formatarDuracao());
	}
}
