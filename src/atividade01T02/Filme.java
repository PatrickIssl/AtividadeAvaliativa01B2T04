package atividade01T02;

public class Filme {
    private String nome;
    private int nota;

    public Filme(String nome, int nota) {
        if (nome == null || nome.isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ser nulo nem em branco!");
        }
        if (nota < 0 || nota > 5) {
            throw new IllegalArgumentException("A nota deve estar entre 0 e 5!");
        }
        this.nome = nome;
        this.nota = nota;
    }

    public Filme() {}

    public void digitarNome(String nomeAtribuido) {
        if (nomeAtribuido != null && !nomeAtribuido.isEmpty()) {
            nome = nomeAtribuido;
        } else {
            System.out.println("Nome inválido!");
        }
    }

    public void digitarNota(int notaAtribuida) {
        if (notaAtribuida >= 0 && notaAtribuida <= 5) {
            nota = notaAtribuida;
        } else {
            System.out.println("Nota inválida!");
        }
    }

    public void exibir() {
        System.out.println("Filme: " + nome + " | Nota: " + nota + " ⭐");
    }

    public String getNome() {
        return nome;
    }

    public int getNota() {
        return nota;
    }
}
