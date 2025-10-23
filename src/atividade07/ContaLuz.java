package atividade07; 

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
        if (consumoKwh <= 0) {
            System.out.println("Consumo inválido Definido como 100 kWh.");
            this.consumoKwh = 100;
        } else {
            this.consumoKwh = consumoKwh;
        }
    }

    public double getValorKwh() {
        return valorKwh;
    }

    public void setValorKwh(double valorKwh) {
        if (valorKwh <= 0) {
            System.out.println("Valor por kWh inválido Definido como R$ 0.75.");
            this.valorKwh = 0.75;
        } else {
            this.valorKwh = valorKwh;
        }
    }

    public double calcularValorTotal() {
        return consumoKwh * valorKwh; 
    }

    public void exibir() {
        System.out.printf(" Consumo: %.2f kWh | Valor por kWh: R$ %.2f | Total: R$ %.2f%n",
                consumoKwh, valorKwh, calcularValorTotal());
    }
}
