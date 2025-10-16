package fag.objetos;

public class ContaBancaria {

	private String titular;
	private double saldo;
	
	public ContaBancaria(String titular, double saldo) {
		super();
		this.titular = titular;
		this.saldo = saldo;
	}

	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		if (titular != null && !titular.isBlank()) {
			this.titular = titular; 
			// NÃO PERMITE O ''TITULAR'' VIR VAZIO
		}
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	
	public void depositar(double valor) {
		if (valor > 0) {
			saldo += valor;
		}
	}
	
	public void sacar(double valor) {
		if (saldo >= valor) {
			saldo -= valor;
		}
	}
	
	public void mostrarInformacoes() {
		System.out.println("Titular: " + titular);
		System.out.println("Saldo atual: " + String.format("%.2f", saldo));
	}
	
	
	
	
}
