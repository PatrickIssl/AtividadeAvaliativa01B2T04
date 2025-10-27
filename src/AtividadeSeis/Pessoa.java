package AtividadeSeis;

public class Pessoa {

    String nome;
    double peso;
    double altura;

    public Pessoa(String nome, double peso, double altura) {
        if (nome == null || nome.trim().isEmpty()) {
            this.nome = "Fulano";
        } else {
            this.nome = nome;
        }
        
        if (peso <= 0) {
            this.peso = 70;
        } else {
            this.peso = peso;
        }
        
        if (altura <= 0) {
            this.altura = 1.70;
        } else {
            this.altura = altura;
        }
    }

    public double calculaIMC() {
        return peso / (altura * altura);
    }

    public String veComoTa() {
        double imc = calculaIMC();

        if (imc < 18.5) {
            return "Ta magro demais, come mais";
        } else if (imc < 25) {
            return "Ta no peso ideal, suave";
        } else if (imc < 30) {
            return "Ta acima do peso, da uma caminhada";
        } else if (imc < 35) {
            return "Ta obeso, melhor fazer dieta";
        } else if (imc < 40) {
            return "Obesidade forte, cuida da saude";
        } else {
            return "Obesidade muito alta, procura um medico";
        }
    }

    public static void main(String[] args) {
        Pessoa joao = new Pessoa("João", 70.0, 1.75);

        System.out.println("Nome: " + joao.nome);
        System.out.println("IMC: " + String.format("%.1f", joao.calculaIMC()));
        System.out.println("Status: " + joao.veComoTa());
    }
}