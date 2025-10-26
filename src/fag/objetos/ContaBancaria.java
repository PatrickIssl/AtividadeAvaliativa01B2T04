package fag.objetos;

public class ContaBancaria {
	
	private 	String titular;
	private double saldo;

	public ContaBancaria(){
	
	}
	public ContaBancaria(String titular, double saldo) {
		setTitular(titular);
		this.saldo = saldo;
	}
	
	public String getTitular(){
		return this.titular;
	}
	public void setTitular(String titular) {
		if(titular != null && !titular.isBlank()) {
			this.titular = titular;
		}
	}
	public double getSaldo() {
		return this.saldo;
	}
	
	public void depositar(double saldo) {
		if(saldo >= 0) {
			this.saldo += saldo;
		}
	}
	public void sacar(double saldo) {
		if((this.saldo - saldo) >= 0) {
			this.saldo -= saldo;	
		}
	}
	
}
