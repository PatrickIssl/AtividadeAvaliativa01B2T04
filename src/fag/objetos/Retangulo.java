package fag.objetos;

public class Retangulo {
	private double largura;
	private double altura;

	public Retangulo(double largura, double altura) {
		setLargura(largura);
		setAltura(altura);
	}

	public double getLargura() {
		return largura;
	}

	public void setLargura(double largura) {
		if (largura > 0) {
			this.largura = largura; } 
		else {
			System.out.printf("\nLargura inválida!"); }
	}

	public double getAltura() {
		return altura;
	}

	public void setAltura(double altura) {
		if (altura > 0) {
			this.altura = altura; } 
		else {
			System.out.printf("\nAltura inválida!"); }
	}

	public double area() {
		return largura * altura;
	}

	public double perimetro() {
		return 2 * (largura + altura);
	}

	public void exibir() {
		System.out.printf("\nRetângulo: \n Largura=%.2f \n Altura=%.2f \n Área=%.2f \n Perímetro=%.2f\n", largura,altura, area(), perimetro());
	}

}
