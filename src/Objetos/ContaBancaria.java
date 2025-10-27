package Objetos;

public class ContaBancaria {
    private String titular;
    private double saldo;

    // Construtor
    public ContaBancaria(String titular, double saldoInicial) {
        setTitular(titular);
        setSaldo(saldoInicial);
    }

    // Getters e Setters
    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        if (titular == null || titular.trim().isEmpty()) {
            System.out.println("Erro: o titular não pode ser vazio!");
        } else {
            this.titular = titular;
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        if (saldo < 0) {
            System.out.println("Erro: saldo não pode ser negativo!");
        } else {
            this.saldo = saldo;
        }
    }

    // Métodos
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
        } else {
            System.out.println("Erro: valor do depósito deve ser positivo!");
        }
    }

    public void sacar(double valor) {
        if (valor > 0 && saldo - valor >= 0) {
            saldo -= valor;
        } else {
            System.out.println("Erro: saque inválido!");
        }
        }
    }