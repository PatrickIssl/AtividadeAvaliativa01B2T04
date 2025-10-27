import java.util.Scanner;

public class Musica {
    private String titulo;
    private int duracaoSegundos;

    public Musica() {}

    public Musica(String titulo, int duracaoSegundos) {
        setTitulo(titulo);
        setDuracaoSegundos(duracaoSegundos);
    }

    public String getTitulo() { return titulo; }
    public int getDuracaoSegundos() { return duracaoSegundos; }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            System.out.println("ERRO: Título não pode ser vazio!");
            this.titulo = null;
            return;
        }
        this.titulo = titulo.trim();
    }

    public void setDuracaoSegundos(int duracaoSegundos) {
        if (duracaoSegundos <= 0) {
            System.out.println("ERRO: Duração deve ser maior que 0!");
            this.duracaoSegundos = 0;
            return;
        }
        this.duracaoSegundos = duracaoSegundos;
    }

    public String formatarDuracao() {
        if (duracaoSegundos <= 0) return "00:00";
        int minutos = duracaoSegundos / 60;
        int segundos = duracaoSegundos % 60;
        return String.format("%02d:%02d", minutos, segundos);
    }

    public void exibir() {
        if (titulo == null || duracaoSegundos <= 0) {
            System.out.println("Música inválida.");
            return;
        }
        System.out.printf("Música: %s | Duração: %s%n", titulo, formatarDuracao());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Musica[] musicas = new Musica[2];

        System.out.println("=== CADASTRO DE MÚSICAS ===");

        for (int i = 0; i < 2; i++) {
            System.out.printf("%n--- Música %d ---%n", i + 1);
            System.out.print("Título: ");
            String titulo = sc.nextLine();

            System.out.print("Duração (em segundos): ");
            String durStr = sc.nextLine();

            Musica musica = new Musica();
            musica.setTitulo(titulo);

            try {
                int duracao = Integer.parseInt(durStr);
                musica.setDuracaoSegundos(duracao);
            } catch (NumberFormatException e) {
                System.out.println("ERRO: Duração deve ser um número inteiro!");
            }

            musicas[i] = musica;
        }

       
        System.out.println("\n=== REPRODUÇÃO ===");
        for (Musica m : musicas) {
            m.exibir();
        }

        sc.close();
    }
}