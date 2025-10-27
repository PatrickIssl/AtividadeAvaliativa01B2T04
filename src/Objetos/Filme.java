package Objetos;

public class Filme {
    private String titulo;
    private double avaliacao;

    // Construtores
    public Filme() {}

    public Filme(String titulo, double avaliacao) {
        setTitulo(titulo);
        setAvaliacao(avaliacao);
    }

    // Getters e Setters
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            System.out.println("Erro: título não pode ser vazio!");
        } else {
            this.titulo = titulo;
        }
    }

    public double getAvaliacao() {
        return avaliacao;
    }

    public void setAvaliacao(double avaliacao) {
        if (avaliacao >= 0 && avaliacao <= 5) {
            this.avaliacao = avaliacao;
        } else {
            System.out.println("Erro: avaliação deve estar entre 0 e 5!");
        }
    }

    // Método
    public void exibir() {
        System.out.println("Filme: " + titulo + " | Avaliação: " + avaliacao + "⭐");
    }
}