package FernandoFolador;

public class Retangulo {

	  private double largura;
	    private double altura;

	    public Retangulo(double largura, double altura) {
	        if (largura > 0) this.largura = largura;
	        if (altura > 0) this.altura = altura;
	    }

	    public double area() {
	        return largura * altura;
	    }

	    public double perimetro() {
	        return 2 * (largura + altura);
	    }
}
