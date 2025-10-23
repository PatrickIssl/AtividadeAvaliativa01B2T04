package fag.objetos;

public class Funcionario {
	private String nome;
	private double salario;

	public Funcionario(String nome, double salario) {
		setNome(nome);
		setSalario(salario);
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		if (nome != null && !nome.isBlank()) {
			this.nome = nome; } 
		else {
			System.out.printf("\nNome inválido!"); }
	}

	public double getSalario() {
		return salario;
	}

	public void setSalario(double salario) {
		if (salario >= 0) {
			this.salario = salario; } 
		else {
			System.out.printf("\nSalário inválido!"); }
	}

	public void aumentarSalario(double percentual) {
		if (percentual > 0) {
			this.salario = this.salario + (this.salario * percentual / 100.0); } 
		else {
			System.out.printf("\nPercentual inválido!"); }
	}

	public void exibir() {
		System.out.printf("\nFuncionário: %s \nSalário: R$ %.2f", nome, salario);
	}
}
