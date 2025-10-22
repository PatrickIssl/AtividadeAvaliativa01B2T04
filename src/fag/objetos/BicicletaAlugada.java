package fag.objetos;

public class BicicletaAlugada {
	private int horas;
	private double valorhora;
	
	public BicicletaAlugada(int horas, double valorhora) {
		setHoras(horas);
		setValorhora(valorhora);
	}
	
	public int getHoras() {
		return horas;
	}
	public void setHoras(int horas) {
		if (horas >= 1) {
			this.horas = horas;
		}
	}
	
	public double getValorhora() {
		return valorhora;
	}
	public void setValorhora(double valorhora) {
		if (valorhora > 0) {
			this.valorhora = valorhora;
		}
	}
	
	public double calcularValor() {
		return horas * valorhora;
	}
}
