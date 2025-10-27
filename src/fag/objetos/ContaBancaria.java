package fag.objetos;

public class ContaBancaria {

	private String titular;
	private double saldo;


	public ContaBancaria() {

	}

	public ContaBancaria(String titular, double saldo) {
		setSaldo(saldo);
		setTitular(titular);
	}
	public String getTitular() {
	return titular;
	}

	public void setTitular(String titular) {			
		if (titular != null  && !titular.isBlank()) {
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
		if(valor> 0 ) {
			this.saldo += valor;
		}
		else {
			System.out.println("Insira um valor positivo!");
		}
	}
	public void sacar(double valor) {		
		if (valor <= saldo) {
			this.saldo -= valor;
		}
		else {
			System.out.println("Valor de saque supera o saldo!");
		}
	}


}