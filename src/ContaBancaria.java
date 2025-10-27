import java.util.Scanner;

public class ContaBancaria {
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldoInicial) {
        if (titular == null || titular.trim().isEmpty()) {
            throw new IllegalArgumentException("Titular não pode ser vazio.");
        }
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("Saldo inicial não pode ser negativo.");
        }
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Erro: Valor do depósito deve ser positivo.");
            return;
        }
        this.saldo += valor;
        System.out.printf("Depósito de R$%.2f realizado com sucesso!%n", valor);
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Erro: Valor do saque deve ser positivo.");
            return;
        }
        if (valor > this.saldo) {
            System.out.printf("Erro: Saldo insuficiente! Você tem R$%.2f%n", this.saldo);
            return;
        }
        this.saldo -= valor;
        System.out.printf("Saque de R$%.2f realizado com sucesso!%n", valor);
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o nome do titular: ");
        String titular = scanner.nextLine();

        System.out.print("Digite o saldo inicial: R$ ");
        double saldoInicial = scanner.nextDouble();
        scanner.nextLine(); 

        ContaBancaria conta = new ContaBancaria(titular, saldoInicial);

        int opcao;
        do {
            System.out.println("\n==================================");
            System.out.println("        BANCO DA QUEL");
            System.out.println("==================================");
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Ver saldo");
            System.out.println("0 - Sair");
            System.out.println("==================================");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcao) {
                case 1:
                    System.out.print("Quanto deseja depositar? R$ ");
                    double deposito = scanner.nextDouble();
                    conta.depositar(deposito);
                    break;

                case 2:
                    System.out.print("Quanto deseja sacar? R$ ");
                    double saque = scanner.nextDouble();
                    conta.sacar(saque);
                    break;

                case 3:
                    System.out.printf("Titular: %s%n", conta.getTitular());
                    System.out.printf("Saldo atual: R$%.2f%n", conta.getSaldo());
                    break;

                case 0:
                    System.out.println("Obrigado por usar o Banco da Quel! Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();
    }
}
