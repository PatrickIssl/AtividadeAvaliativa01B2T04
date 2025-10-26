package fag;

public class Retangulo {
	
	 private double largura;
	    private double altura;

	    public Retangulo() {
	    }

	    public Retangulo(double largura, double altura) {
	        setLargura(largura);
	        setAltura(altura);
	    }

	    public double getLargura() {
	        return largura;
	    }

	    public void setLargura(double largura) {
	        if (largura > 0) {
	            this.largura = largura;
	        } else {
	            System.out.println("Erro: largura deve ser maior que 0!");
	            this.largura = 1;
	        }
	    }

	    public double getAltura() {
	        return altura;
	    }

	    public void setAltura(double altura) {
	        if (altura > 0) {
	            this.altura = altura;
	        } else {
	            System.out.println("Erro: altura deve ser maior que 0!");
	            this.altura = 1;
	        }
	    }

	    public double area() {
	        return largura * altura;
	    }

	    public double perimetro() {
	        return 2 * (largura + altura);
	    }

}
