import java.util.Scanner;

public class AtividadeBanco {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Solicita dados da conta
        System.out.print("Digite o nome do titular: ");
        String titular = entrada.nextLine();

        System.out.print("Digite o saldo inicial: R$ ");
        double saldo = entrada.nextDouble();

        // Cria a conta bancária
        ContaBancaria conta = new ContaBancaria(titular, saldo);

        // Depositar valor
        System.out.print("Digite o valor a depositar: R$ ");
        double valorDeposito = entrada.nextDouble();
        conta.depositar(valorDeposito);

        // Sacar valor
        System.out.print("Digite o valor a sacar: R$ ");
        double valorSaque = entrada.nextDouble();
        conta.sacar(valorSaque);

        // Mostra o saldo final
        System.out.printf("\nSaldo final da conta de %s: R$ %.2f\n", conta.getTitular(), conta.getSaldo());

        entrada.close();
    }
}

class ContaBancaria {
    private String titular;
    private double saldo;

    // Construtor
    public ContaBancaria(String titular, double saldo) {
        setTitular(titular);
        setSaldo(saldo);
    }

    // Setters com validação
    public void setTitular(String titular) {
        if (titular == null || titular.trim().isEmpty()) {
            this.titular = "Titular inválido";
        } else {
            this.titular = titular;
        }
    }

    public void setSaldo(double saldo) {
        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            this.saldo = 0;
        }
    }

    // Getters
    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    // Método para depositar (apenas valores positivos)
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
        } else {
            System.out.println("Valor inválido para depósito!");
        }
    }

    // Método para sacar (não permite saldo negativo)
    public void sacar(double valor) {
        if (valor > 0) {
            if (valor <= saldo) {
                saldo -= valor;
            } else {
                System.out.println("Saldo insuficiente para saque!");
            }
        } else {
            System.out.println("Valor inválido para saque!");
        }
    }
}
