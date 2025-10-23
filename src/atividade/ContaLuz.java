package atividade;

public class ContaLuz {
	private double consumoKwh;
	private double valorKwh;

	public double getConsumoKwh() {
		return consumoKwh;
	}

	public double getValorKwh() {
		return valorKwh;
	}

	public void setConsumoKwh(double consumoKwh) {
		if (consumoKwh > 0) {
			this.consumoKwh = consumoKwh;
		} 
	}

	public void setValorKwh(double valorKwh) {
		if (valorKwh > 0) {
			this.valorKwh = valorKwh;
		}
	}

	public double calcularValorTotal() {
		return this.consumoKwh * this.valorKwh;
	}
}