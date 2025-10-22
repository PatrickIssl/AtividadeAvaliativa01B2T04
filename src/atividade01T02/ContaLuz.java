package atividade01T02;

public class ContaLuz {
    private double valorKwh;
    private double consumoKwh;

    public ContaLuz(double valorKwh, double consumoKwh) {
        if (valorKwh <= 0) {
            throw new IllegalArgumentException("Valor KWh deve ser maior que zero!");
        }
        if (consumoKwh <= 0) {
            throw new IllegalArgumentException("Consumo deve ser maior que zero!");
        }
        this.valorKwh = valorKwh;
        this.consumoKwh = consumoKwh;
    }

    public void calcularValorTotal() {
        double resposta = valorKwh * consumoKwh;
        System.out.println("Valor total da conta de luz: R$" + resposta);
    }
}
