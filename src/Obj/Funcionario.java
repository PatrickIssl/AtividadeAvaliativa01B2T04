package Obj;

public class Funcionario {
    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        setNome(nome);
        setSalario(salario);
    }

    public String getNome() { return nome; }

    public void setNome(String nome) {
        if (nome == null || nome.isEmpty())
            System.out.println("Nome não pode ser vazio.");
        else this.nome = nome;
    }

    public double getSalario() { return salario; }

    public void setSalario(double salario) {
        if (salario < 0)
            System.out.println("Salário não pode ser negativo.");
        else this.salario = salario;
    }

    public void aumentarSalario(double percentual) {
        if (percentual > 0) salario += salario * (percentual / 100);
    }
}
