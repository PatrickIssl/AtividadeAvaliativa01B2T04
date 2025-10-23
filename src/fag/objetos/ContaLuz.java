package fag.objetos;

public class ContaLuz {
	private double consumoKwh;
	private double valorKwh;

	public ContaLuz() {
	}

	public ContaLuz(double consumoKwh, double valorKwh) {
		setConsumoKwh(consumoKwh);
		setValorKwh(valorKwh);
	}

	public double getConsumoKwh() {
		return consumoKwh;
	}

	public void setConsumoKwh(double consumoKwh) {
		if (consumoKwh <= 0) {
			System.out.println("Erro: o consumo deve ser maior que 0 kWh.");
		} else {
			this.consumoKwh = consumoKwh;
		}
	}

	public double getValorKwh() {
		return valorKwh;
	}

	public void setValorKwh(double valorKwh) {
		if (valorKwh <= 0) {
			System.out.println("Erro: o valor por kWh deve ser maior que 0.");
		} else {
			this.valorKwh = valorKwh;
		}
	}

	public double calcularValorTotal() {
		return consumoKwh * valorKwh;
	}
}
