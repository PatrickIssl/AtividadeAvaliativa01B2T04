package PicaDasGalaxia;

public class Funcionario {
    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.setNome(nome);
        this.setSalario(salario);
    }

    private void setNome(String nome) {
        if (!nome.isBlank()) {
            this.nome = nome;
        }
    }

    private void setSalario(double salario) {
        if (salario >= 0) {
            this.salario = salario;
        }
    }

    public String consultarNome() {
        return this.nome;
    }

    public double consultarSalario() {
        return this.salario;
    }

    public void aumentarSalario(double percentual) {
        if (percentual > 0) {
            this.salario += this.salario * (percentual / 100);
        }
    }
}