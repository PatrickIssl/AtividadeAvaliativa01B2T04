package FernandoFolador;

public class Musica {

	 private String titulo;
	    private int duracaoSegundos;

	    public Musica(String titulo, int duracaoSegundos) {
	        setTitulo(titulo);
	        setDuracaoSegundos(duracaoSegundos);
	    }

	    public void setTitulo(String titulo) {
	        if (titulo != null && !titulo.isEmpty()) this.titulo = titulo;
	    }

	    public void setDuracaoSegundos(int duracaoSegundos) {
	        if (duracaoSegundos > 0) this.duracaoSegundos = duracaoSegundos;
	    }

	    public String formatarDuracao() {
	        int minutos = duracaoSegundos / 60;
	        int segundos = duracaoSegundos % 60;
	        return minutos + ":" + String.format("%02d", segundos);
	    }

	    public String getTitulo() {
	        return titulo;
	    }
}
