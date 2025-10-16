package fag.objetos;

public class Filme {

	private String titulo;
	private double avaliacao;
	
	public Filme() {
		// CONSTRUTOR VAZIO - PRA CORRIGIR PARAMETRIZACAO
	}
	
	// CONSTRUTOR 
	public Filme(String titulo, double avaliacao) {
		setTitulo(titulo);
		setAvaliacao(avaliacao);
	}
	
	// SETTERS E GETTERS
	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		if (titulo != null && !titulo.isBlank()) {
			this.titulo = titulo;
			// NAO PERMITE O TITULO VIR VAZIO
		}
	}

	public double getAvaliacao() {
		return avaliacao;
	}

	public void setAvaliacao(double avaliacao) {
        if (avaliacao >= 0 && avaliacao <= 5) {
            this.avaliacao = avaliacao;
            // NAO PERMITE A AVALIACAO NAO MAIOR QUE 5 NEM MENOR QUE 0
        } else {
            throw new IllegalArgumentException("A avaliação deve estar entre 0 e 5.");
            // AVISA O USUARIO
        }
	}
	
	// METODOS
	
	public void exibir() {
		
		System.out.println("Titulo: " + titulo);
		System.out.println("Avaliacao: " + avaliacao);
		
	}
	
	
}
