import java.util.Scanner;

public class AtividadeIMC {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o nome da pessoa: ");
        String nome = entrada.nextLine();

        System.out.print("Digite o peso (kg): ");
        double peso = entrada.nextDouble();

        System.out.print("Digite a altura (m): ");
        double altura = entrada.nextDouble();

        Pessoa pessoa = new Pessoa(nome, peso, altura);

        double imc = pessoa.calcularIMC();

        System.out.println("\n--- Resultado ---");
        System.out.println("Nome: " + pessoa.getNome());
        System.out.printf("IMC: %.2f\n", imc);
        System.out.println("Classificação: " + pessoa.classificacaoIMC());

        entrada.close();
    }
}

class Pessoa {
    private String nome;
    private double peso;
    private double altura;

    public Pessoa(String nome, double peso, double altura) {
        setNome(nome);
        setPeso(peso);
        setAltura(altura);
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            this.nome = "Nome inválido";
        } else {
            this.nome = nome;
        }
    }

    public void setPeso(double peso) {
        if (peso > 0) {
            this.peso = peso;
        } else {
            this.peso = 1; 
        }
    }

    public void setAltura(double altura) {
        if (altura > 0) {
            this.altura = altura;
        } else {
            this.altura = 1; 
        }
    }

    public String getNome() {
        return nome;
    }

    public double getPeso() {
        return peso;
    }

    public double getAltura() {
        return altura;
    }

    public double calcularIMC() {
        return peso / (altura * altura);
    }

    public String classificacaoIMC() {
        double imc = calcularIMC();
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
