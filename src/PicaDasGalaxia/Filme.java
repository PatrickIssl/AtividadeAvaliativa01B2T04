package PicaDasGalaxia;

public class Filme {
    private String titulo;
    private double avaliacao;

    public Filme() {
    }

    public Filme(String titulo, double avaliacao) {
        this.setTitulo(titulo);
        this.setAvaliacao(avaliacao);
    }

    private void setTitulo(String titulo) {
        if (!titulo.isBlank()) {
            this.titulo = titulo;
        }
    }

    private void setAvaliacao(double avaliacao) {
        if (avaliacao >= 0 && avaliacao <= 5) {
            this.avaliacao = avaliacao;
        }
    }

    public String consultarTitulo() {
        return this.titulo;
    }

    public double consultarAvaliacao() {
        return this.avaliacao;
    }

    public void exibir() {
        System.out.println("Filme: " + this.titulo + " | Avaliação: " + this.avaliacao + " ⭐");
    }
}