package atividade06; 

public class Pessoa {
    private String nome;
    private double peso;
    private double altura;

    
    public Pessoa(String nome, double peso, double altura) {
        setNome(nome);
        setPeso(peso);
        setAltura(altura);
    }

   
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("Nome inválido! Definido como 'Sem nome'.");
            this.nome = "Sem nome";
        } else {
            this.nome = nome;
        }
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        if (peso <= 0) {
            System.out.println("Peso inválido! Definido como 70 kg.");
            this.peso = 70;
        } else {
            this.peso = peso;
        }
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        if (altura <= 0) {
            System.out.println("Altura inválida! Definida como 1.70 m.");
            this.altura = 1.70;
        } else {
            this.altura = altura;
        }
    }

    
    public double calcularIMC() {
        return peso / (altura * altura);
    }

    
    public String classificacaoIMC() {
        double imc = calcularIMC();
        if (imc < 18.5) {
            return "Abaixo do peso";
        } else if (imc < 24.9) {
            return "Peso normal";
        } else if (imc < 29.9) {
            return "Sobrepeso";
        } else if (imc < 34.9) {
            return "Obesidade grau I";
        } else if (imc < 39.9) {
            return "Obesidade grau II";
        } else {
            return "Obesidade grau III (mórbida)";
        }
    }

    public void exibir() {
        System.out.printf(" %s - IMC: %.2f (%s)%n", nome, calcularIMC(), classificacaoIMC());
    }
}
