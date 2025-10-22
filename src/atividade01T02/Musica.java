package atividade01T02;

public class Musica {
    private String titulo;
    private int duracao;

    public Musica(String titulo, int duracao) {
        if (titulo == null || titulo.isEmpty()) {
            throw new IllegalArgumentException("O título não pode ser nulo nem vazio!");
        }
        if (duracao <= 0) {
            throw new IllegalArgumentException("A duração não pode ser zero nem negativa!");
        }
        this.titulo = titulo;
        this.duracao = duracao;
    }

    public void ajustarMusica() {
        System.out.printf("Título: %s | Duração: %d:%02d\n", titulo, duracao / 60, duracao % 60);
    }

    public int getDuracao() {
        return duracao;
    }

    public String getTitulo() {
        return titulo;
    }
}
