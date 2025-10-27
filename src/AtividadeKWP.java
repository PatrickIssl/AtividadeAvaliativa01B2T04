import java.util.Scanner;

public class AtividadeKWP {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o consumo em kWh: ");
        double consumo = entrada.nextDouble();

        System.out.print("Digite o valor por kWh: R$ ");
        double valorKwh = entrada.nextDouble();

        ContaLuz conta = new ContaLuz(consumo, valorKwh);

        double valorTotal = conta.calcularValorTotal();

        System.out.printf("\nValor a pagar: R$ %.2f\n", valorTotal);

        entrada.close();
    }
}

class ContaLuz {
    private double consumoKwh;
    private double valorKwh;

    public ContaLuz(double consumoKwh, double valorKwh) {
        setConsumoKwh(consumoKwh);
        setValorKwh(valorKwh);
    }

    public void setConsumoKwh(double consumoKwh) {
        if (consumoKwh > 0) {
            this.consumoKwh = consumoKwh;
        } else {
            this.consumoKwh = 0;
        }
    }

    public void setValorKwh(double valorKwh) {
        if (valorKwh > 0) {
            this.valorKwh = valorKwh;
        } else {
            this.valorKwh = 0;
        }
    }

    public double getConsumoKwh() {
        return consumoKwh;
    }

    public double getValorKwh() {
        return valorKwh;
    }

    public double calcularValorTotal() {
        return consumoKwh * valorKwh;
    }
}
