package atividade;

public class Aluguel {
	private int horas;
	private double valorh;
	
	public Aluguel(int horas,double valorh) {
		this.horas = horas;
		this.valorh = valorh;
	}
	
	public int getHoras() {
		return this.horas;
	}
	public double getValorh() {
		return this.valorh;
	}
	public void horas(int horas) {
		if(horas >= 1) {
			this.horas = horas;
		}
		else {
			System.out.println("Não é possivel ter menos de uma hora");
		}
	}
	public void valorh(double valor) {
		if(valor > 0) {
			this.valorh = valorh;
		}
		else {
			System.out.println("Não é possivel ter valor negativo");
		}
	}
	public double calcularvalor() {
		return this.horas * this.valorh;
	}
}
