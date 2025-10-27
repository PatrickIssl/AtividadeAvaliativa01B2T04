package conta;

public class ContaBancaria {
	private String titular;
	private double saldo;
	
	public ContaBancaria(String titular, double saldoInicial) {
		setTitular(titular);
		setSaldo(saldoInicial);
	}
	
	public void setTitular (String titular) {
		if (titular == null) {
			System.out.println("O nome do titular não pode ser vazio.");
			
		}
		this.titular = titular;
	}
	
	public String getTitular() {
		return titular;
	}
	
	public void setSaldo( double saldo) {
		if (saldo < 0) {
			System.out.println("O saldo não pode ser negativo.");
		}
		this.saldo = saldo;
	}
	
	public double getSaldo() {
		return saldo;
	}
	
	public void depositar(double valor) {
		if (valor <= 0) {
			System.out.println("O valor do depósito deve ser positivo.");
		} else {
			saldo += valor;
			System.out.println("Depósito de R$" + valor + " realizado com sucesso.");
		}
	}
	public void sacar (double valor) {
		if (valor <= 0) {
			System.out.println("O valor do saque deve ser positivo.");
		} else if (valor > saldo) {
			System.out.println("saldo insuficiente para saque.");
		} else {
			saldo -= valor;
			System.out.println("Saque de R$" + valor + " realizado com sucesso.");
		}
	}
	
	}


