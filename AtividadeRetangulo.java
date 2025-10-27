public class AtividadeRetangulo {
    public static void main(String[] args) {
 
        Retangulo r = new Retangulo(5, 3);

        System.out.println("Área do retângulo: " + r.area());
        System.out.println("Perímetro do retângulo: " + r.perimetro());
    }
}

class Retangulo {
    private double largura;
    private double altura;

    public Retangulo(double largura, double altura) {
        if (largura > 0) {
            this.largura = largura;
        } else {
            this.largura = 1; 
        }

        if (altura > 0) {
            this.altura = altura;
        } else {
            this.altura = 1; 
        }
    }

    public double area() {
        return largura * altura;
    }

    public double perimetro() {
        return 2 * (largura + altura);
    }

    public double getLargura() {
        return largura;
    }

    public void setLargura(double largura) {
        if (largura > 0) {
            this.largura = largura;
        }
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        if (altura > 0) {
            this.altura = altura;
        }
    }
}
