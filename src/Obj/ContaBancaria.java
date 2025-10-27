package Obj;

public class ContaBancaria {
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldo) {
        setTitular(titular);
        setSaldo(saldo);
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        if (titular == null || titular.isEmpty()) {
            System.out.println("Titular não pode ser vazio.");
        } else {
            this.titular = titular;
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        if (saldo < 0) {
            System.out.println("Saldo não pode ser negativo.");
        } else {
            this.saldo = saldo;
        }
    }

    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
        else System.out.println("Valor inválido.");
    }

    public void sacar(double valor) {
        if (valor > 0 && saldo >= valor) saldo -= valor;
        else System.out.println("Saldo insuficiente ou valor inválido.");
    }
}
