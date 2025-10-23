package fag.objetos;

public class ContaBancaria {
	private String titular;
	private double saldo;

	public ContaBancaria(String titular, double saldoInicial) {
		setTitular(titular);
		setSaldo(saldoInicial);
	}

	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		if (titular != null && !titular.isBlank()) {
			this.titular = titular;
		}
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		if (saldo >= 0) {
			this.saldo = saldo;
		}
	}

	public void depositar(double valor) {
		if (valor > 0) {
			saldo += valor;
			System.out.printf("\nDepósito de R$ %.2f realizado com sucesso!", valor); } 
		else {
			System.out.printf("\nValor de depósito inválido."); }
	}

	public void sacar(double valor) {
		if (valor <= saldo && valor > 0) {
			saldo -= valor;
			System.out.printf("\nSaque de R$ %.2f realizado com sucesso!", valor); } 
		else if (valor > saldo) {
			System.out.printf("\nSaldo insuficiente para saque."); } 
		else {
			System.out.printf("\nValor de saque inválido."); }
	}
}
