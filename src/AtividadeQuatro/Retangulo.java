package AtividadeQuatro;

public class Retangulo {

    private double largura;
    private double altura;

    public Retangulo() {
        this.largura = 1;
        this.altura = 1;
    }

    public Retangulo(double largura, double altura) {
        if(largura > 0) {
            this.largura = largura;
        } else {
            this.largura = 1;
        }
        
        if(altura > 0) {
            this.altura = altura;
        } else {
            this.altura = 1;
        }
    }

    public double pegaLargura() {
        return largura;
    }

    public void mudaLargura(double nova) {
        if(nova > 0) {
            largura = nova;
        } else {
            System.out.println("Largura tem que ser maior que zero, né");
        }
    }

    public double pegaAltura() {
        return altura;
    }

    public void mudaAltura(double nova) {
        if(nova > 0) {
            altura = nova;
        } else {
            System.out.println("Altura tem que ser maior que zero, po");
        }
    }

    public double calculaArea() {
        return largura * altura;
    }

    public double calculaPerimetro() {
        return 2 * (largura + altura);
    }
}
