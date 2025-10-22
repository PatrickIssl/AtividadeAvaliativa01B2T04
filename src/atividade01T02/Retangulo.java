package atividade01T02;

public class Retangulo {
    private int altura;
    private int base;

    public Retangulo(int altura, int base) {
        if (altura <= 0) {
            throw new IllegalArgumentException("A altura não pode ser zero nem negativa!");
        }
        if (base <= 0) {
            throw new IllegalArgumentException("A base não pode ser zero nem negativa!");
        }
        this.altura = altura;
        this.base = base;
    }

    public void area() {
        int area = base * altura;
        System.out.println("Área do retângulo: " + area);
    }

    public void perimetro() {
        int perimetro = 2 * (base + altura);
        System.out.println("Perímetro do retângulo: " + perimetro);
    }

    public int getAltura() {
        return altura;
    }

    public int getBase() {
        return base;
    }
}
