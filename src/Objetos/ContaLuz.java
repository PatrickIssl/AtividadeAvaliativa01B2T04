package Objetos;

public class ContaLuz {
    private double consumoKwh;
    private double valorKwh;

    public ContaLuz(double consumoKwh, double valorKwh) {
        setConsumoKwh(consumoKwh);
        setValorKwh(valorKwh);
    }

    public void setConsumoKwh(double consumoKwh) {
        if (consumoKwh > 0) this.consumoKwh = consumoKwh;
        else System.out.println("Consumo inválido!");
    }

    public void setValorKwh(double valorKwh) {
        if (valorKwh > 0) this.valorKwh = valorKwh;
        else System.out.println("Valor inválido!");
    }

    public double calcularValorTotal() {
        return consumoKwh * valorKwh;
    }
}
