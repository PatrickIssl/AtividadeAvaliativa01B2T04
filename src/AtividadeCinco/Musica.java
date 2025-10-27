package AtividadeCinco;

public class Musica {

    private String nome;
    private double tempoSegundos;

    public Musica() {}

    public Musica(String nome, double tempoSegundos) {
        this.nome = nome;
        if(tempoSegundos > 0) {
            this.tempoSegundos = tempoSegundos;
        } else {
            System.out.println("Tempo da música não pode ser zero ou negativo");
            this.tempoSegundos = 180; 
        }
    }

    public String pegaNome() {
        return nome;
    }

    public void botaNome(String nomeNovo) {
        if(nomeNovo != null && !nomeNovo.trim().isEmpty()) {
            this.nome = nomeNovo;
        }
    }

    public double pegaTempo() {
        return tempoSegundos;
    }

    public void botaTempo(double tempoNovo) {
        if(tempoNovo > 0) {
            this.tempoSegundos = tempoNovo;
        } else {
            System.out.println("Não rola, tempo tem que ser positivo");
        }
    }

    public double converterParaMinutos() {
        return tempoSegundos / 60;
    }
}