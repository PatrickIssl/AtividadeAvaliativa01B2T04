package PicaDasGalaxia;

public class ContaBancaria {
    private String titular;
    private double saldo;

    public ContaBancaria(String titular) {
        this.setTitular(titular);
    }

    public ContaBancaria(String titular, double saldo) {
        this.setTitular(titular);
        if (saldo >= 0) {
            this.saldo = saldo;
        }
    }

    private void setTitular(String titular) {
        if (!titular.isBlank()) {
            this.titular = titular;
        }
    }

    public String consultarTitular() {
        return this.titular;
    }

    public double consultarSaldo() {
        return this.saldo;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            return;
        }
        System.out.println("Depósito inválido. Insira uma quantia positiva.");
    }

    public void sacar(double valor) {
        if (this.saldo - valor >= 0) {
            this.saldo -= valor;
            return;
        }
        System.out.println("Saque inválido. Saldo insuficiente.");
    }
}
