import java.util.Scanner;

public class Filme {
    private String titulo;
    private double avaliacao;

  
    public Filme() {}


    public Filme(String titulo, double avaliacao) {
        setTitulo(titulo);
        setAvaliacao(avaliacao);
    }


    public String getTitulo() { return titulo; }
    public double getAvaliacao() { return avaliacao; }

    
    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            System.out.println("ERRO: Título não pode ser vazio!");
            this.titulo = null; 
            return;
        }
        this.titulo = titulo.trim();
    }

    public void setAvaliacao(double avaliacao) {
        if (avaliacao < 0 || avaliacao > 5) {
            System.out.println("ERRO: Avaliação deve ser entre 0 e 5!");
            return;
        }
        this.avaliacao = avaliacao;
    }

  
    public void exibir() {
        if (titulo == null) {
            System.out.println("Filme inválido (sem título).");
            return;
        }
        System.out.printf("Filme: %s | Avaliação: %.1f %s%n", titulo, avaliacao, "estrela");
    }

    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Filme[] filmes = new Filme[2];

        for (int i = 0; i < 2; i++) {
            System.out.printf("%n=== FILME %d ===%n", i + 1);
            System.out.print("Título: ");
            String titulo = sc.nextLine();

            System.out.print("Avaliação (0 a 5): ");
            String avalStr = sc.nextLine();

            Filme filme = new Filme();
            filme.setTitulo(titulo);

            try {
                double avaliacao = Double.parseDouble(avalStr);
                filme.setAvaliacao(avaliacao);
            } catch (NumberFormatException e) {
                System.out.println("ERRO: Digite um número válido para avaliação!");
            }

            filmes[i] = filme;
        }

      
        System.out.println("\n=== EXIBIÇÃO DOS FILMES ===");
        for (Filme f : filmes) {
            f.exibir();
        }

        sc.close();
    }
}