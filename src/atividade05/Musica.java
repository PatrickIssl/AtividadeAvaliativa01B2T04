package atividade05; 

public class Musica {
    private String titulo;
    private int duracaoSegundos;
  
    public Musica(String titulo, int duracaoSegundos) {
        setTitulo(titulo);
        setDuracaoSegundos(duracaoSegundos);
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

    public int getDuracaoSegundos() {
        return duracaoSegundos;
    }

    public void setDuracaoSegundos(int duracaoSegundos) {
        if (duracaoSegundos <= 0) {
            System.out.println("Duração inválida! Definida como 60 segundos.");
            this.duracaoSegundos = 60; 
        } else {
            this.duracaoSegundos = duracaoSegundos;
        }
    }

    
    public String formatarDuracao() {
        int minutos = duracaoSegundos / 60;
        int segundos = duracaoSegundos % 60;
        return String.format("%02d:%02d", minutos, segundos);
    }

    public void exibir() {
        System.out.println(" " + titulo + " (" + formatarDuracao() + ")");
    }
}
