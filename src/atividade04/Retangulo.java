package atividade04;

public class Retangulo {
    private double largura;
    private double altura;

    
    public Retangulo() {}

    public Retangulo(double largura, double altura) {
        setLargura(largura);
        setAltura(altura);
    }

    public double getLargura() {
        return largura;
    }

    public void setLargura(double largura) {
        if (largura <= 0) {
            System.out.println("⚠️ Largura inválida! Definida como 1.");
            this.largura = 1;
        } else {
            this.largura = largura;
        }
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        if (altura <= 0) {
            System.out.println("Altura inválida! Definida como 1.");
            this.altura = 1;
        } else {
            this.altura = altura;
        }
    }

    public double area() {
        return largura * altura;
    }

    public double perimetro() {
        return 2 * (largura + altura);
    }

    public void exibir() {
        System.out.println("Retângulo: " + largura + " x " + altura);
        System.out.println("Área: " + area());
        System.out.println("Perímetro: " + perimetro());
    }
}
