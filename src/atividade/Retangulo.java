package atividade;

public class Retangulo {
	private double altura;
	private double largura;
	
	public Retangulo(double altura, double largura) {
		this.altura = altura;
		this.largura = largura;		
	}
	public double getAltura() {
		return this.altura;
	}
	public double getLargura() {
		return this.largura;
	}
	public void setAltura(double valor) {
		if(valor > 0) {
			this.altura = altura;
			return;
		}
		else { System.out.println("A altura deve ser maior do que 0"); }
	}
	public void setLargura(double outrovalor) {
		if(outrovalor > 0) {
			this.largura = largura;
			return;
		}
		else { System.out.println("A largura deve ser maior do que 0"); }
	}
	public double getArea() {
		return this.largura * this.altura;
	}
	public double getPerimetro() {
		return (this.largura * this.altura)*2;
	}
}

