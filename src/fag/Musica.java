package fag;

public class Musica {
	private String titulo;
    private int duracaoSegundos;

    public Musica(String titulo, int duracaoSegundos) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("O título não pode ser vazio.");
        }
        if (duracaoSegundos <= 0) {
            throw new IllegalArgumentException("A duração deve ser maior que zero.");
        }
        this.titulo = titulo;
        this.duracaoSegundos = duracaoSegundos;
    }

    public String formatarDuracao() {
        int minutos = duracaoSegundos / 60;
        int segundos = duracaoSegundos % 60;
        return String.format("%02d:%02d", minutos, segundos);
    }

    public String getTitulo() {
        return titulo;
    }

}
