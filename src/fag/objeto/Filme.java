
package fag.objeto;

public class Filme {
	
	private String titulo;
	private Double avaliacao;
	
	public Filme() {}
		public Filme (String titulo, Double avaliacao) {
			setTitulo(titulo);
			setAvaliacao(avaliacao);
			
		} 
	

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		if(titulo == null) {
			System.out.println("titulo nao pode ser vazio");
		
		
		}	this.titulo = titulo;
		
		
		}
	

	public Double getAvaliacao() {
		return avaliacao;
	}

	public void setAvaliacao(Double avaliacao) {
		if(avaliacao < 0 || avaliacao > 5) {
			System.out.println("avaliacao deve ser entre 0 e 5");
		}
		
		this.avaliacao = avaliacao;
	}  public void exibir() {
        System.out.println("Filme: " + titulo + " | Avaliação: " + avaliacao + " ⭐");
    }


}
