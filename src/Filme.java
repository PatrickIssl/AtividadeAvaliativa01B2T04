package trabaioTop;

public class Filme {
    private String titulo;
    private double avaliacao;

    public Filme(String titulo, double avaliacao) {
        setTitulo(titulo);
        setAvaliacao(avaliacao);
    }

    public String getTitulo() { return titulo; }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty())
            throw new IllegalArgumentException("Título não pode ser vazio.");
        this.titulo = titulo;
    }

    public double getAvaliacao() { return avaliacao; }

    public void setAvaliacao(double avaliacao) {
        if (avaliacao < 0 || avaliacao > 5)
            throw new IllegalArgumentException("Avaliação deve estar entre 0 e 5.");
        this.avaliacao = avaliacao;
    }

    public void exibir() {
        System.out.println("Filme: " + titulo + " | Avaliação: " + avaliacao + " ⭐");
    }
}
