package Objetos;

public class Pessoa {
    private String nome;
    private double peso;
    private double altura;

    public Pessoa(String nome, double peso, double altura) {
        setNome(nome);
        setPeso(peso);
        setAltura(altura);
    }

    public String getNome() { return nome; }
    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty())
            System.out.println("Nome inválido!");
        else this.nome = nome;
    }

    public double getPeso() { return peso; }
    public void setPeso(double peso) {
        if (peso > 0) this.peso = peso;
        else System.out.println("Peso inválido!");
    }

    public double getAltura() { return altura; }
    public void setAltura(double altura) {
        if (altura > 0) this.altura = altura;
        else System.out.println("Altura inválida!");
    }

    public double calcularIMC() {
        return peso / (altura * altura);
    }

    public String classificacaoIMC() {
        double imc = calcularIMC();
        if (imc < 18.5) return "Abaixo do peso";
        else if (imc < 25) return "Normal";
        else if (imc < 30) return "Sobrepeso";
        else return "Obesidade";
    }

}
