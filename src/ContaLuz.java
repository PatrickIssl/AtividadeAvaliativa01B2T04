package trabaioTop;

public class ContaLuz {
    private double consumoKwh;
    private double valorKwh;

    public ContaLuz(double consumoKwh, double valorKwh) {
        setConsumoKwh(consumoKwh);
        setValorKwh(valorKwh);
    }

    public void setConsumoKwh(double consumoKwh) {
        if (consumoKwh <= 0)
            throw new IllegalArgumentException("Consumo deve ser positivo.");
        this.consumoKwh = consumoKwh;
    }

    public void setValorKwh(double valorKwh) {
        if (valorKwh <= 0)
            throw new IllegalArgumentException("Valor do kWh deve ser positivo.");
        this.valorKwh = valorKwh;
    }

    public double calcularValorTotal() {
        return consumoKwh * valorKwh;
    }
}
