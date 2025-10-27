package trabaioTop;

public class ContaBancaria {
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldoInicial) {
        setTitular(titular);
        setSaldo(saldoInicial);
    }

    public String getTitular() { return titular; }

    public void setTitular(String titular) {
        if (titular == null || titular.trim().isEmpty())
            throw new IllegalArgumentException("Titular não pode ser vazio.");
        this.titular = titular;
    }

    public double getSaldo() { return saldo; }

    private void setSaldo(double saldo) {
        if (saldo < 0)
            throw new IllegalArgumentException("Saldo não pode ser negativo.");
        this.saldo = saldo;
    }

    public void depositar(double valor) {
        if (valor <= 0)
            throw new IllegalArgumentException("Depósito deve ser positivo.");
        saldo += valor;
    }

    public void sacar(double valor) {
        if (valor <= 0)
            throw new IllegalArgumentException("Saque deve ser positivo.");
        if (saldo - valor < 0)
            throw new IllegalArgumentException("Saldo insuficiente.");
        saldo -= valor;
    }
}
