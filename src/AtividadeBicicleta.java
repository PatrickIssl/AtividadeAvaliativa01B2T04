import java.util.Scanner;

public class AtividadeBicicleta {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite a quantidade de horas de aluguel: ");
        int horas = entrada.nextInt();

        System.out.print("Digite o valor por hora: R$ ");
        double valorHora = entrada.nextDouble();

        BicicletaAlugada bicicleta = new BicicletaAlugada(horas, valorHora);

        double valorTotal = bicicleta.calcularValor();

        System.out.printf("\nValor do aluguel: R$ %.2f\n", valorTotal);

        entrada.close();
    }
}

class BicicletaAlugada {
    private int horas;
    private double valorHora;

    public BicicletaAlugada(int horas, double valorHora) {
        setHoras(horas);
        setValorHora(valorHora);
    }

    public void setHoras(int horas) {
        if (horas >= 1) {
            this.horas = horas;
        } else {
            this.horas = 1;
        }
    }

    public void setValorHora(double valorHora) {
        if (valorHora > 0) {
            this.valorHora = valorHora;
        } else {
            this.valorHora = 0;
        }
    }

    public int getHoras() {
        return horas;
    }

    public double getValorHora() {
        return valorHora;
    }

    public double calcularValor() {
        return horas * valorHora;
    }
}
