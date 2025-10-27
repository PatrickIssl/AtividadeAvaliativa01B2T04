package conta;

public class Retangulo {
	private double largura;
	private double altura;
	
	public Retangulo(double largura, double altura) {
		setLargura (largura);
		setAltura(altura);
	}
	public void setLargura(double largura) {
		if (largura <= 0) {
			System.out.println("A largura deve ser maior que zero.");
		} else {
			this.largura = largura;
		}
	}
	public void setAltura(double altura ) {
		if (altura <=0) {
			System.out.println("A altura deve ser maior que zero.");
		} else {
			this.altura = altura;
		}
	}
	public double getLargura() {
		return largura;
	}
	public double getAltura() {
		return altura;
	}
	public double area() {
		return largura * altura;
	}
	public double perimetro() {
		return 2 * (largura + altura);
	}
}
