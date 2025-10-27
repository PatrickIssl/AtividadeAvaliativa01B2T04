package AtividadeDois;

public class Filme {

    private String nome;
    private double nota;

    public Filme(String nome, double nota) {
        this.nome = nome;
        if(nota >= 0 && nota <= 5) {
            this.nota = nota;
        } else {
            
            System.out.println("Nota errada, tente novamente");
        }
    }

    public String pegaNome() {
        return nome;
    }

    public void mudaNome(String nomeNovo) {
        if(nomeNovo != null && nomeNovo.length() > 0) {
            this.nome = nomeNovo;
        }
    }

    public double pegaNota() {
        return nota;
    }

    public void mudaNota(double notaNova) {
        if(notaNova >= 0 && notaNova <= 5) {
            this.nota = notaNova;
        } else {
            System.out.println("A nota tem que ser entre 0 e 5");
        }
    }

    public void mostra() {
        System.out.println("Filme: " + nome);
        System.out.println("Nota: " + nota);
    }
}