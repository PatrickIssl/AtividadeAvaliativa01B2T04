import java.util.Scanner;

public class AtividadeMusica {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o título da primeira música: ");
        String titulo1 = entrada.nextLine();

        System.out.print("Digite a duração em segundos: ");
        int duracao1 = entrada.nextInt();
        entrada.nextLine(); 

        Musica m1 = new Musica(titulo1, duracao1);

        System.out.print("\nDigite o título da segunda música: ");
        String titulo2 = entrada.nextLine();

        System.out.print("Digite a duração em segundos: ");
        int duracao2 = entrada.nextInt();

        Musica m2 = new Musica(titulo2, duracao2);

        System.out.println("\n--- Músicas ---");
        System.out.println(m1.getTitulo() + " - " + m1.formatarDuracao());
        System.out.println(m2.getTitulo() + " - " + m2.formatarDuracao());

        entrada.close();
    }
}

class Musica {
    private String titulo;
    private int duracaoSegundos;

    public Musica(String titulo, int duracaoSegundos) {
        setTitulo(titulo);
        setDuracaoSegundos(duracaoSegundos);
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            this.titulo = "Título inválido";
        } else {
            this.titulo = titulo;
        }
    }

    public void setDuracaoSegundos(int duracaoSegundos) {
        if (duracaoSegundos > 0) {
            this.duracaoSegundos = duracaoSegundos;
        } else {
            this.duracaoSegundos = 0;
        }
    }

    public String getTitulo() {
        return titulo;
    }

    public int getDuracaoSegundos() {
        return duracaoSegundos;
    }

    public String formatarDuracao() {
        int minutos = duracaoSegundos / 60;
        int segundos = duracaoSegundos % 60;
        return String.format("%02d:%02d", minutos, segundos);
    }
}
