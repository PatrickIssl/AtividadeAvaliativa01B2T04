import java.util.Scanner;

public class BicicletaAlugada {
    private int horas;
    private double valorHora;

    public BicicletaAlugada() {}

    public BicicletaAlugada(int horas, double valorHora) {
        setHoras(horas);
        setValorHora(valorHora);
    }


    public int getHoras() { return horas; }
    public double getValorHora() { return valorHora; }

    public void setHoras(int horas) {
        if (horas < 1) {
            System.out.println("ERRO: Horas devem ser no mínimo 1!");
            this.horas = 0;
            return;
        }
        this.horas = horas;
    }

    public void setValorHora(double valorHora) {
        if (valorHora <= 0) {
            System.out.println("ERRO: Valor por hora deve ser maior que 0!");
            this.valorHora = 0;
            return;
        }
        this.valorHora = valorHora;
    }

    public double calcularValor() {
        if (horas < 1 || valorHora <= 0) return 0.0;
        return horas * valorHora;
    }

    public void exibir() {
        if (horas < 1 || valorHora <= 0) {
            System.out.println("Aluguel inválido (valores incorretos).");
            return;
        }
        System.out.printf("Horas alugadas: %d%n", horas);
        System.out.printf("Valor por hora: R$ %.2f%n", valorHora);
        System.out.printf("Valor total a pagar: R$ %.2f%n", calcularValor());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== ALUGUEL DE BICICLETA ===");
        System.out.print("Quantas horas deseja alugar? ");
        String horasStr = sc.nextLine();

        System.out.print("Valor por hora (R$): ");
        String valorStr = sc.nextLine();

        BicicletaAlugada aluguel = new BicicletaAlugada();

        try {
            int horas = Integer.parseInt(horasStr);
            aluguel.setHoras(horas);
        } catch (NumberFormatException e) {
            System.out.println("ERRO: Horas devem ser um número inteiro!");
        }

        try {
            double valor = Double.parseDouble(valorStr);
            aluguel.setValorHora(valor);
        } catch (NumberFormatException e) {
            System.out.println("ERRO: Valor por hora deve ser um número!");
        }

        System.out.println("\n=== RESUMO DO ALUGUEL ===");
        aluguel.exibir();

        sc.close();
    }
}