import java.util.Scanner;

public class Retangulo {
    private double largura;
    private double altura;

    public Retangulo() {}

    public Retangulo(double largura, double altura) {
        setLargura(largura);
        setAltura(altura);
    }

    public double getLargura() { return largura; }
    public double getAltura() { return altura; }

    public void setLargura(double largura) {
        if (largura <= 0) {
            System.out.println("ERRO: Largura deve ser maior que 0!");
            this.largura = 0; // marca como inválido
            return;
        }
        this.largura = largura;
    }

    public void setAltura(double altura) {
        if (altura <= 0) {
            System.out.println("ERRO: Altura deve ser maior que 0!");
            this.altura = 0; // marca como inválido
            return;
        }
        this.altura = altura;
    }

    public double area() {
        if (largura <= 0 || altura <= 0) return 0;
        return largura * altura;
    }

    public double perimetro() {
        if (largura <= 0 || altura <= 0) return 0;
        return 2 * (largura + altura);
    }

    
    public void exibir() {
        if (largura <= 0 || altura <= 0) {
            System.out.println("Retângulo inválido (valores não positivos).");
            return;
        }
        System.out.printf("Retângulo: %.2f x %.2f%n", largura, altura);
        System.out.printf("Área: %.2f%n", area());
        System.out.printf("Perímetro: %.2f%n", perimetro());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== RETÂNGULO ===");
        System.out.print("Largura: ");
        String largStr = sc.nextLine();

        System.out.print("Altura: ");
        String altStr = sc.nextLine();

        Retangulo ret = new Retangulo();

        try {
            double largura = Double.parseDouble(largStr);
            ret.setLargura(largura);
        } catch (NumberFormatException e) {
            System.out.println("ERRO: Largura deve ser um número!");
        }

        try {
            double altura = Double.parseDouble(altStr);
            ret.setAltura(altura);
        } catch (NumberFormatException e) {
            System.out.println("ERRO: Altura deve ser um número!");
        }

        System.out.println();
        ret.exibir();

        sc.close();
    }
}