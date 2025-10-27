import java.util.Scanner;

public class AtividadeSalario {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o nome do funcionário: ");
        String nome = entrada.nextLine();

        System.out.print("Digite o salário do funcionário: ");
        double salario = entrada.nextDouble();
        Funcionario func = new Funcionario(nome, salario);

        System.out.println("\nSalário atual: R$ " + func.getSalario());

        System.out.print("Digite o percentual de aumento (%): ");
        double percentual = entrada.nextDouble();

        double salarioAntes = func.getSalario();

        func.aumentarSalario(percentual);

        System.out.println("\n--- Resultado ---");
        System.out.println("Funcionário: " + func.getNome());
        System.out.println("Salário antes do aumento: R$ " + salarioAntes);
        System.out.println("Salário após o aumento:  R$ " + func.getSalario());

        entrada.close();
    }
}

class Funcionario {
    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        setNome(nome);
        setSalario(salario);
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            this.nome = "Nome inválido";
        } else {
            this.nome = nome;
        }
    }

    public void setSalario(double salario) {
        if (salario < 0) {
            this.salario = 0;
        } else {
            this.salario = salario;
        }
    }

    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }

    public void aumentarSalario(double percentual) {
        if (percentual > 0) {
            salario += salario * (percentual / 100);
        } else {
            System.out.println("Percentual inválido!");
        }
    }
}
