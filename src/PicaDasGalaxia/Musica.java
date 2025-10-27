package PicaDasGalaxia;

public class Musica {
    private String titulo;
    private int duracaoSegundos;

    public Musica(String titulo, int duracaoSegundos) {
        this.setTitulo(titulo);
        this.setDuracaoSegundos(duracaoSegundos);
    }

    private void setTitulo(String titulo) {
        if (!titulo.isBlank()) {
            this.titulo = titulo;
        }
    }

    private void setDuracaoSegundos(int duracaoSegundos) {
        if (duracaoSegundos > 0) {
            this.duracaoSegundos = duracaoSegundos;
        }
    }

    public String consultarTitulo() {
        return this.titulo;
    }

    public int consultarDuracaoSegundos() {
        return this.duracaoSegundos;
    }

    public String formatarDuracao() {
        int minutos = this.duracaoSegundos / 60;
        int segundos = this.duracaoSegundos % 60;
        return minutos + ":" + (segundos < 10 ? "0" : "") + segundos;
    }
}