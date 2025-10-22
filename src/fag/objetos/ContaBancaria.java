package fag.objetos;

public class ContaBancaria {
	private String titular;
	private double saldo;
	
	public ContaBancaria() {
	}
	
	public ContaBancaria(String titular, double saldo) {
		SetTitular(titular);
		SetSaldo(saldo);
	}
	
	public String GetTitular() {
		return this.titular;
	}
	public void SetTitular(String titular) {
		if (!titular.isBlank()) {
			this.titular = titular;
		} 
	}
	
	public double GetSaldo() {
		return this.saldo;
	}
	public void SetSaldo(double saldo) {
		if (saldo > 0) {
			this.saldo = saldo;
		} 
	}
	
	public void Depositar(double deposito) {
		if (deposito > 0) {
			this.saldo += deposito;
		}
	}
	public void Sacar(double saque) {
		if(saque < this.saldo) {
			this.saldo = this.saldo - saque;
		}
		else {
			System.out.println("saldo insufisiente");
		}
	}
}
