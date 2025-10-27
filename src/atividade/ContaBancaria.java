package atividade;

public class ContaBancaria {
	private String titular;
	private double saldo;
	public ContaBancaria(String titular, double Saldo) {
		setTitular(titular);
		setSaldo(Saldo);
		}
	public void setTitular(String titular) {
		if(titular !=null && !titular.isBlank()) {
		this.titular = titular;
		}
	}
	public void setSaldo(double Saldo) {
		if (saldo > 0 ) {
		this.saldo = saldo;
		}
	}
	public String vertitular() {
		return this.titular;
	}
	public double versaldo() {
		return this.saldo;
	}
		public void deposito(double dinheiro) {
			if(dinheiro > 0) {
				this.saldo += dinheiro;
						return;
			
			}
		}
		public void saque(double dinheiro) {
			if(this.saldo - dinheiro >= 0) {
				this.saldo -= dinheiro;
				return;
			}
			
			System.out.println("Você não tem dinheiro suficiente para sacar");
		}
		public void termino() {
			System.out.println("Titular: " + this.titular);
			System.out.println("Saldo: " + this.saldo);
			
		}
		
}
