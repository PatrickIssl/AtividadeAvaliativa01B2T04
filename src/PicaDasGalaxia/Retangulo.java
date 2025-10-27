package PicaDasGalaxia;

public class Retangulo {
    private double largura;
    private double altura;

    public Retangulo(double largura, double altura) {
        this.setLargura(largura);
        this.setAltura(altura);
    }

    private void setLargura(double largura) {
        if (largura > 0) {
            this.largura = largura;
        }
    }

    private void setAltura(double altura) {
        if (altura > 0) {
            this.altura = altura;
        }
    }

    public double consultarLargura() {
        return this.largura;
    }

    public double consultarAltura() {
        return this.altura;
    }

    public double area() {
        return this.largura * this.altura;
    }

    public double perimetro() {
        return 2 * (this.largura + this.altura);
    }
}
