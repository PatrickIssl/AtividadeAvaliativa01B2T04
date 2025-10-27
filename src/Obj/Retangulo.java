package Obj;

public class Retangulo {
    private double largura;
    private double altura;

    public Retangulo(double largura, double altura) {
        setLargura(largura);
        setAltura(altura);
    }

    public double getLargura() { return largura; }
    public void setLargura(double largura) {
        if (largura <= 0)
            System.out.println("Largura inválida.");
        else this.largura = largura;
    }

    public double getAltura() { return altura; }
    public void setAltura(double altura) {
        if (altura <= 0)
            System.out.println("Altura inválida.");
        else this.altura = altura;
    }

    public double area() { return largura * altura; }
    public double perimetro() { return 2 * (largura + altura); }
}
