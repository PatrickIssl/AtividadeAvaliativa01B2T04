package atividade01T02;

public class Pessoa {
    private double peso;
    private double altura;
    private String nome;

    public Pessoa(double peso, double altura, String nome) {
        if (nome == null || nome.isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ser nulo nem vazio!");
        }
        if (altura <= 0) {
            throw new IllegalArgumentException("A altura deve ser maior que zero!");
        }
        if (peso <= 0) {
            throw new IllegalArgumentException("O peso deve ser maior que zero!");
        }
        this.nome = nome;
        this.altura = altura;
        this.peso = peso;
    }

    public double calculaIMC() {
        return peso / (altura * altura);
    }

    public void classificacaoIMC() {
        double imc = calculaIMC();
        if (imc <= 18.5) System.out.println("Magreza");
        else if (imc <= 24.9) System.out.println("Normal");
        else if (imc <= 29.9) System.out.println("Sobrepeso");
        else if (imc <= 39.9) System.out.println("Obesidade II");
        else System.out.println("Obesidade Grave");
    }
}
