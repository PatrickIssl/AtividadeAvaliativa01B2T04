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
		if (titular == null || titular.isBlank()) {
			System.out.println("Erro: o nome do titular não pode ser vazio.");
		} else {
			this.titular = titular;
		}
	}

	public double getSaldo() {
		return saldo;
	}

	private void setSaldo(double saldo) {
		if (saldo < 0) {
			System.out.println("Erro: o saldo inicial não pode ser negativo.");
		} else {
			this.saldo = saldo;
		}
	}

	public void depositar(double valor) {
		if (valor > 0) {
			saldo += valor;
			System.out.println("Depósito de R$" + valor + " realizado com sucesso!");
		} else {
			System.out.println("Erro: o valor do depósito deve ser positivo.");
		}
	}

	public void sacar(double valor) {
		if (valor <= 0) {
			System.out.println("Erro: o valor do saque deve ser positivo.");
		} else if (valor > saldo) {
			System.out.println("Erro: saldo insuficiente para saque de R$" + valor);
		} else {
			saldo -= valor;
			System.out.println("Saque de R$" + valor + " realizado com sucesso!");
		}
	}

}