package fag.objetos;

public class Retangulo {
	private double altura;
	private double largura;
	
	public Retangulo(double altura, double largura) {
		setAltura(altura);
		setLargura(largura);
	}
	
	public double getAltura() {
		return this.altura;
	}
	public void setAltura(double altura) {
		if (altura > 0) {
			this.altura = altura;
		}
	}
	
	public double getLargura() {
		return this.largura;
	}
	public void setLargura(double largura) {
		if (largura > 0) {
			this.largura = largura;
		}
	}
	
	public double area() {
		return altura * largura;
	}
	public double perimetro() {
		return  2 * (largura + altura);
	}
}
