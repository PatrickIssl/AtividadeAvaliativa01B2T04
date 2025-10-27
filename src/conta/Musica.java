package conta;

public class Musica {
	private String titulo;
	private int duracaoSegundos;
	
	public Musica (String titulo, int duracaoSegundos) {
		setTitulo(titulo);
		setDuracaoSegundos(duracaoSegundos);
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
	public void setDuracaoSegundos(int duracaoSegundos) {
		if(duracaoSegundos <=0) {
			System.out.println("A duração deve ser maior que zero.");
		} else {
			this.duracaoSegundos = duracaoSegundos;
		}
	}
	public int getDuracaoSegundos() {
		return duracaoSegundos;
	}
	public String formatarDuracao() {
		int minutos = duracaoSegundos / 60;
		int segundos = duracaoSegundos % 60;
		return String.format("%02d:%02d", minutos, segundos);
	}
}
