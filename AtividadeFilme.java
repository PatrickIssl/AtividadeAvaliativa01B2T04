import java.util.Scanner;

public class AtividadeFilme {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o título do primeiro filme: ");
        String titulo1 = entrada.nextLine();

        System.out.print("Digite a avaliação do filme (0 a 5): ");
        double avaliacao1 = entrada.nextDouble();
        entrada.nextLine(); 

        Filme filme1 = new Filme(titulo1, avaliacao1);

    
        System.out.print("\nDigite o título do segundo filme: ");
        String titulo2 = entrada.nextLine();

        System.out.print("Digite a avaliação do filme (0 a 5): ");
        double avaliacao2 = entrada.nextDouble();

        Filme filme2 = new Filme(titulo2, avaliacao2);

        System.out.println("\n--- Lista de Filmes ---");
        filme1.exibir();
        filme2.exibir();

        entrada.close();
    }
}

class Filme {
    private String titulo;
    private double avaliacao;

    public Filme() {
        this.titulo = "Sem título";
        this.avaliacao = 0;
    }

    public Filme(String titulo, double avaliacao) {
        setTitulo(titulo);
        setAvaliacao(avaliacao);
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            this.titulo = "Título inválido";
        } else {
            this.titulo = titulo;
        }
    }

    public void setAvaliacao(double avaliacao) {
        if (avaliacao < 0 || avaliacao > 5) {
            this.avaliacao = 0;
            System.out.println("Avaliação inválida! Foi definido como 0.");
        } else {
            this.avaliacao = avaliacao;
        }
    }

    public void exibir() {
        System.out.println("Filme: " + titulo + " | Avaliação: " + avaliacao + " ⭐");
    }
}
