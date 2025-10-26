package fag;

public class Filme {
	   private String titulo;
	    private double avaliacao;

	    
	    public Filme() {
	    }

	    
	    public Filme(String titulo, double avaliacao) {
	        setTitulo(titulo);
	        setAvaliacao(avaliacao);
	    }

	    
	    public String getTitulo() {
	        return titulo;
	    }

	    public void setTitulo(String titulo) {
	        if (titulo != null && !titulo.isBlank()) {
	            this.titulo = titulo;
	        } else {
	            System.out.println("Erro: o título não pode ser vazio!");
	            this.titulo = "Sem título";
	        }
	    }

	    
	    public double getAvaliacao() {
	        return avaliacao;
	    }

	    public void setAvaliacao(double avaliacao) {
	        if (avaliacao >= 0 && avaliacao <= 5) {
	            this.avaliacao = avaliacao;
	        } else {
	            System.out.println("Erro: a avaliação deve estar entre 0 e 5!");
	            this.avaliacao = 0;
	        }
	    }

	    
	    public void exibir() {
	        System.out.printf("Filme: %s | Avaliação: %.1f ⭐%n", titulo, avaliacao);
	    }
	}