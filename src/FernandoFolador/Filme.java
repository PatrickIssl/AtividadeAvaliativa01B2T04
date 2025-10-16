package FernandoFolador;

public class Filme {

	 private String titulo;
	    private double avaliacao;

	    public Filme() {}

	    public Filme(String titulo, double avaliacao) {
	        setTitulo(titulo);
	        setAvaliacao(avaliacao);
	    }

	    public void exibir() {
	        System.out.println("Filme: " + titulo + " | Avaliação: " + avaliacao + " ⭐");
	    }

	    public void setTitulo(String titulo) {
	        if (titulo != null && !titulo.isEmpty()) this.titulo = titulo;
	    }

	    public void setAvaliacao(double avaliacao) {
	        if (avaliacao >= 0 && avaliacao <= 5) this.avaliacao = avaliacao;
	    }
}
