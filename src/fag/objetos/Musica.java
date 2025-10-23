package fag.objetos;

public class Musica {
	private String titulo;
	private int secs;
	
	public Musica(String titulo, int secs) {
		if(titulo!=null&&!titulo.isBlank()) {
			this.titulo=titulo;
		}else {
			System.out.println("nome invalido");
		}
		if(secs>0) {
			this.secs=secs;
		}else {
		System.out.println("tempo invalido");	
		}
	}
	public String formatarDuracao() {
		int mins=secs/60;
		int segs=secs%60;
		return String.format("%02d:%d", mins, segs);}
	
	public String getTitulo() {
		return titulo;
}
}