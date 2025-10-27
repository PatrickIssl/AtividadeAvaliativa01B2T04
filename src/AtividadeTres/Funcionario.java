package AtividadeTres;

public class Funcionario {
    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public String pegaNome() {
        return this.nome;
    }

    public double pegaSalario() {
        return this.salario;
    }

    public void darAumento(double porcentagem) {
        if (porcentagem <= 0) {
            System.out.println("Não rola aumento com porcentagem negativa ou zero");
            return;
        }

        double aumento = this.salario * (porcentagem / 100.0);
        this.salario += aumento;
        System.out.println("Aumento dado! Novo salário: R$ " + this.salario);
    }
}