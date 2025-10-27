package conta;

public class ContaLuz {
	private double consumoKwh;
	private double valorKwh;
	
	public ContaLuz(double consumoKwh, double valorKwh) {
		setConsumoKwh(consumoKwh);
		setValorKwh(valorKwh);
	}
	public void setConsumoKwh (double consumoKwh) {
		if (consumoKwh <= 0) {
			System.out.println("O consumo deve ser maior que zero.");
		} else {
			this.consumoKwh = consumoKwh;
		}
	}
	public void setValorKwh (double valorKwh) {
		if (valorKwh <= 0) {
			System.out.println("O valor por kWh deve ser maior que zero.");
		} else {
			this.valorKwh = valorKwh;
		}
	}
	public double calcularValorTotal() {
		return consumoKwh * valorKwh;
	}
}
