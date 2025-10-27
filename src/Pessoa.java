import java.util.Scanner;

public class Pessoa {
    private String nome;
    private double peso;
    private double altura;
    
    public Pessoa() {}

    public Pessoa(String nome, double peso, double altura) {
        setNome(nome);
        setPeso(peso);
        setAltura(altura);
    }

    public String getNome() { return nome; }
    public double getPeso() { return peso; }
    public double getAltura() { return altura; }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("ERRO: Nome não pode ser vazio!");
            this.nome = null;
            return;
        }
        this.nome = nome.trim();
    }

    public void setPeso(double peso) {
        if (peso <= 0) {
            System.out.println("ERRO: Peso deve ser maior que 0!");
            this.peso = 0;
            return;
        }
        this.peso = peso;
    }

    public void setAltura(double altura) {
        if (altura <= 0) {
            System.out.println("ERRO: Altura deve ser maior que 0!");
            this.altura = 0;
            return;
        }
        this.altura = altura;
    }

    public double calcularIMC() {
        if (altura <= 0 || peso <= 0) return 0.0;
        return peso / (altura * altura);
    }

    public String classificacaoIMC() {
        double imc = calcularIMC();
        if (imc <= 0) return "Inválido";

        if (imc < 18.5) return "Abaixo do peso";
        else if (imc < 25) return "Normal";
        else if (imc < 30) return "Sobrepeso";
        else if (imc < 35) return "Obesidade Grau I";
        else if (imc < 40) return "Obesidade Grau II";
        else return "Obesidade Grau III";
    }

    public void exibir() {
        if (nome == null || peso <= 0 || altura <= 0) {
            System.out.println("Pessoa inválida (dados incompletos).");
            return;
        }
        System.out.printf("Nome: %s%n", nome);
        System.out.printf("Peso: %.2f kg%n", peso);
        System.out.printf("Altura: %.2f m%n", altura);
        System.out.printf("IMC: %.2f%n", calcularIMC());
        System.out.printf("Classificação: %s%n", classificacaoIMC());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== CÁLCULO DE IMC ===");
        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Peso (kg): ");
        String pesoStr = sc.nextLine();

        System.out.print("Altura (m): ");
        String alturaStr = sc.nextLine();

        Pessoa pessoa = new Pessoa();
        pessoa.setNome(nome);

        try {
            double peso = Double.parseDouble(pesoStr);
            pessoa.setPeso(peso);
        } catch (NumberFormatException e) {
            System.out.println("ERRO: Peso deve ser um número!");
        }

        try {
            double altura = Double.parseDouble(alturaStr);
            pessoa.setAltura(altura);
        } catch (NumberFormatException e) {
            System.out.println("ERRO: Altura deve ser um número!");
        }

        System.out.println("\n=== RESULTADO ===");
        pessoa.exibir();

        sc.close();
    }
}