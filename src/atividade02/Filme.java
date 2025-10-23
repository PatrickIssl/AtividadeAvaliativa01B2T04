package atividade02;

public class Filme {
    private String titulo;
    private double avaliacao;

    public Filme() {
    }

    public Filme(String titulo, double avaliacao) {
        setTitulo(titulo);
        setAvaliacao(avaliacao);
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            System.out.println("Título inválido! Definido como 'Sem título'.");
            this.titulo = "Sem título";
        } else {
            this.titulo = titulo;
        }
    }

    public double getAvaliacao() {
        return avaliacao;
    }

    public void setAvaliacao(double avaliacao) {
        if (avaliacao < 0 || avaliacao > 5) {
            System.out.println("Avaliação inválida (" + avaliacao + ")! Definida como 0.");
            this.avaliacao = 0;
        } else {
            this.avaliacao = avaliacao;
        }
    }

    public void exibir() {
        System.out.println("Filme: " + titulo + " | Avaliação: " + avaliacao + " ⭐");
    }
}
