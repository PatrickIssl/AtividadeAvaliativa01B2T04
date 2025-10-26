package fag.objetos;

public class Musica {
	private String titulo;
	private int duracaoSegundos;
	
	public Musica(String titulo, int duracaoSegundos)
	{
		this.setTitulo(titulo);
		this.setDuracao(duracaoSegundos);
	}
	
	public String getTitulo()
	{
		return this.titulo;
	}
	
	public int getDuracao()
	{
		return this.duracaoSegundos;
	}
	
	public void setTitulo(String novoTitulo)
	{

		if (!novoTitulo.isBlank())
		{
			this.titulo = novoTitulo;
			return;
		}
		System.out.println("Titulo inválido.");
	}
	
	public void setDuracao(int duracaoSegundos)
	{

		if (duracaoSegundos > 0)
		{
			this.duracaoSegundos = duracaoSegundos;
			return;
		}
		System.out.println("Duração inválida.");
	}
	
	public String formatarDuracao()
	{

		double valorConvertido = duracaoSegundos / 60.0;
		
		return Double.toString(valorConvertido);
	}
}