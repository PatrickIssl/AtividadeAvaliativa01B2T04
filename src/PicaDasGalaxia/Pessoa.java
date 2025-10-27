package PicaDasGalaxia;

public class Pessoa {
    private String nome;
    private double peso;
    private double altura;

    public Pessoa(String nome, double peso, double altura) {
        this.setNome(nome);
        this.setPeso(peso);
        this.setAltura(altura);
    }

    private void setNome(String nome) {
        if (!nome.isBlank()) {
            this.nome = nome;
        }
    }

    private void setPeso(double peso) {
        if (peso > 0) {
            this.peso = peso;
        }
    }

    private void setAltura(double altura) {
        if (altura > 0) {
            this.altura = altura;
        }
    }

    public String consultarNome() {
        return this.nome;
    }

    public double consultarPeso() {
        return this.peso;
    }

    public double consultarAltura() {
        return this.altura;
    }

    public double calcularIMC() {
        return this.peso / (this.altura * this.altura);
    }

    public String classificacaoIMC() {
        double imc = this.calcularIMC();
        if (imc < 18.5) {
            return "Abaixo do peso";
        } else if (imc < 25) {
            return "Normal";
        } else if (imc < 30) {
            return "Sobrepeso";
        } else {
            return "Obesidade";
        }
    }
}