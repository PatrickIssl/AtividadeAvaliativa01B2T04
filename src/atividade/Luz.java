package atividade;

public class Luz {
	private double consumo;
	private double valor;
	
	public Luz(double consumo,double valor) {
		this.consumo = consumo;
		this.valor = valor;
	}
	public double getConsumo() {
		return this.consumo;
	}
	public double getValor() {
		return this.valor;
	}
	public void Consumo (double consumo) {
		if (consumo > 0) {
			this.consumo = consumo;
			return;
		}
		else {
			System.out.println("O consumo não pode ser menor que 0");
		}
	}
	public void Valor (double valor) {
		if (valor > 0 ) {
			this.valor = valor;
		}
	
	else {
		System.out.println("O valor não pode ser menor que 0");
		}
	}
	public double calcularValorTotal() {
		return this.consumo * this.valor;
	}
}
