package fag.objetos;

public class Retangulo {
	private double largura;
	private double altura;
	
	public Retangulo(double largura2, double altura2) {	
		if(largura>=0 && altura>=0) {
			this.largura=largura;
			this.altura=altura;
		} else {
			System.out.println("valor invalido");
		}
	}

	public double area() {
		return largura * altura;
	}
	public double perimetro() {
		return 2 *(largura*altura);
	}
}
