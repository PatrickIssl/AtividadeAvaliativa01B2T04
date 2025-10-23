package fag.objetos;

public class ContaLuz {
	private double consumoKwh;
    private double valorKwh;

    public ContaLuz(double consumoKwh, double valorKwh) {
        setConsumoKwh(consumoKwh);
        setValorKwh(valorKwh);
    }

    public double getConsumoKwh() {
        return consumoKwh;
    }

    public void setConsumoKwh(double consumoKwh) {
        if (consumoKwh > 0) {
            this.consumoKwh = consumoKwh; } 
        else {
            System.out.printf("Consumo inválido!"); }
    }

    public double getValorKwh() {
        return valorKwh;
    }

    public void setValorKwh(double valorKwh) {
        if (valorKwh > 0) {
            this.valorKwh = valorKwh; } 
        else {
            System.out.printf("Valor inválido!"); }
    }

    public double calcularValorTotal() {
        return consumoKwh * valorKwh;
    }

    public void exibir() {
        System.out.printf("\nConta de Luz: \n Consumo: %.1f kWh \n Valor/kWh: R$ %.2f \nTotal a pagar: R$ %.2f\n", consumoKwh, valorKwh, calcularValorTotal());
    }
}
