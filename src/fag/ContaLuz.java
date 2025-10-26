package fag;

public class ContaLuz {
	private double consumoKwh;
    private double valorKwh;

    public ContaLuz(double consumoKwh, double valorKwh) {
        if (consumoKwh <= 0) {
            throw new IllegalArgumentException("O consumo deve ser maior que zero.");
        }
        if (valorKwh <= 0) {
            throw new IllegalArgumentException("O valor do kWh deve ser maior que zero.");
        }
        this.consumoKwh = consumoKwh;
        this.valorKwh = valorKwh;
    }

    public double calcularValorTotal() {
        return consumoKwh * valorKwh;
    }

}
