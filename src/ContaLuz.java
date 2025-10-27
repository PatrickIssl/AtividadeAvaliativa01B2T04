import java.util.Scanner;

public class ContaLuz {
    private double consumoKwh;
    private double valorKwh;

    // Construtor vazio
    public ContaLuz() {}

    // Construtor com parâmetros (reutiliza setters)
    public ContaLuz(double consumoKwh, double valorKwh) {
        setConsumoKwh(consumoKwh);
        setValorKwh(valorKwh);
    }

    // Getters
    public double getConsumoKwh() { return consumoKwh; }
    public double getValorKwh() { return valorKwh; }

    // Setters com validação
    public void setConsumoKwh(double consumoKwh) {
        if (consumoKwh <= 0) {
            System.out.println("ERRO: Consumo deve ser maior que 0 kWh!");
            this.consumoKwh = 0;
            return;
        }
        this.consumoKwh = consumoKwh;
    }

    public void setValorKwh(double valorKwh) {
        if (valorKwh <= 0) {
            System.out.println("ERRO: Valor por kWh deve ser maior que 0!");
            this.valorKwh = 0;
            return;
        }
        this.valorKwh = valorKwh;
    }

    // Método calcular valor total
    public double calcularValorTotal() {
        if (consumoKwh <= 0 || valorKwh <= 0) return 0.0;
        return consumoKwh * valorKwh;
    }

    // Método exibir conta
    public void exibir() {
        if (consumoKwh <= 0 || valorKwh <= 0) {
            System.out.println("Conta inválida (valores não positivos).");
            return;
        }
        System.out.printf("Consumo: %.2f kWh%n", consumoKwh);
        System.out.printf("Valor por kWh: R$ %.4f%n", valorKwh);
        System.out.printf("Valor total a pagar: R$ %.2f%n", calcularValorTotal());
    }

    // MAIN
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== CONTA DE LUZ ===");
        System.out.print("Consumo (kWh): ");
        String consStr = sc.nextLine();

        System.out.print("Valor por kWh (R$): ");
        String valStr = sc.nextLine();

        ContaLuz conta = new ContaLuz();

        try {
            double consumo = Double.parseDouble(consStr);
            conta.setConsumoKwh(consumo);
        } catch (NumberFormatException e) {
            System.out.println("ERRO: Consumo deve ser um número!");
        }

        try {
            double valor = Double.parseDouble(valStr);
            conta.setValorKwh(valor);
        } catch (NumberFormatException e) {
            System.out.println("ERRO: Valor por kWh deve ser um número!");
        }

        // Exibir resultado
        System.out.println("\n=== RESULTADO ===");
        conta.exibir();

        sc.close();
    }
}