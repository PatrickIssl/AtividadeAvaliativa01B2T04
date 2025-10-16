package fag.objetos;

public class BicicletaAlugada {

	private int horas;
	private double valorHora;
	
	// CONSTRUTOR
	public BicicletaAlugada(int horas, double valorHora) {
		setHoras(horas);
		setValorHora(valorHora);
	}

	// GETTERS E SETTERS
	public int getHoras() {
		return horas;
	}

	public void setHoras(int horas) {
		if (horas >= 1) {
			this.horas = horas;
		}
	}

	public double getValorHora() {
		return valorHora;
	}

	public void setValorHora(double valorHora) {
		if (valorHora > 0) {
			this.valorHora = valorHora;
		}
	}
	
	// METODOS
	
	public double calcularValor() {
		return horas * valorHora;
	}
	
	
	
}
