import java.util.Scanner;

public class Funcionario {
    private String nome;
    private double salario;

    public Funcionario() {}


    public Funcionario(String nome, double salario) {
        setNome(nome);
        setSalario(salario);
    }

    public String getNome() { return nome; }
    public double getSalario() { return salario; }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("ERRO: Nome não pode ser vazio!");
            this.nome = null;
            return;
        }
        this.nome = nome.trim();
    }

    public void setSalario(double salario) {
        if (salario < 0) {
            System.out.println("ERRO: Salário não pode ser negativo!");
            return;
        }
        this.salario = salario;
    }

    
    public void aumentarSalario(double percentual) {
        if (percentual < 0) {
            System.out.println("ERRO: Percentual não pode ser negativo!");
            return;
        }
        double aumento = salario * (percentual / 100.0);
        salario += aumento;
        System.out.printf("Salário aumentado em %.1f%%: R$%.2f --> R$%.2f%n",
                percentual, salario - aumento, salario);
    }
    
    public void exibir() {
        if (nome == null) {
            System.out.println("Funcionário inválido (nome vazio).");
            return;
        }
        System.out.printf("Funcionário: %s | Salário: R$%.2f%n", nome, salario);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== CADASTRO DO FUNCIONÁRIO ===");
        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Salário atual: R$ ");
        String salStr = sc.nextLine();

        Funcionario func = new Funcionario();
        func.setNome(nome);

        try {
            double salario = Double.parseDouble(salStr);
            func.setSalario(salario);
        } catch (NumberFormatException e) {
            System.out.println("ERRO: Salário deve ser um número!");
        }

     
        System.out.println("\nANTES DO AUMENTO:");
        func.exibir();

        if (func.getNome() != null && func.getSalario() >= 0) {
            System.out.print("\nPercentual de aumento (%): ");
            String percStr = sc.nextLine();
            try {
                double percentual = Double.parseDouble(percStr);
                func.aumentarSalario(percentual);
            } catch (NumberFormatException e) {
                System.out.println("ERRO: Percentual deve ser um número!");
            }
        }
      
        System.out.println("\nDEPOIS DO AUMENTO:");
        func.exibir();

        sc.close();
    }
}