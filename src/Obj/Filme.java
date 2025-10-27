package Obj;

public class Filme {
    private String titulo;
    private double avaliacao;

    public Filme() {}

    public Filme(String titulo, double avaliacao) {
        setTitulo(titulo);
        setAvaliacao(avaliacao);
    }

    public String getTitulo() { return titulo; }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.isEmpty())
            System.out.println("Título não pode ser vazio.");
        else this.titulo = titulo;
    }

    public double getAvaliacao() { return avaliacao; }

    public void setAvaliacao(double avaliacao) {
        if (avaliacao < 0 || avaliacao > 5)
            System.out.println("Avaliação deve ser entre 0 e 5.");
        else this.avaliacao = avaliacao;
    }

    public void exibir() {
        System.out.println("Filme: " + titulo + " | Avaliação: " + avaliacao + " ⭐");
    }
}
