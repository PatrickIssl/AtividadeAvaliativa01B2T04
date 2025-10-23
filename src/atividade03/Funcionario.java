package atividade03;

public class Funcionario {
    private String nome;
    private double salario;

    public Funcionario() {}

    public Funcionario(String nome, double salario) {
        setNome(nome);
        setSalario(salario);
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

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        if (salario < 0) {
            System.out.println("Salário inválido! Definido como 0.");
            this.salario = 0;
        } else {
            this.salario = salario;
        }
    }
  
    public void aumentarSalario(double percentual) {
        if (percentual < 0) {
            System.out.println("Percentual inválido! Nenhum aumento aplicado.");
        } else {
            double aumento = salario * (percentual / 100);
            salario += aumento;
            System.out.println("Salário aumentado em " + percentual + "%.");
        }
    }

    public void exibir() {
        System.out.println("Funcionário: " + nome + " | Salário: R$ " + salario);
    }
}
