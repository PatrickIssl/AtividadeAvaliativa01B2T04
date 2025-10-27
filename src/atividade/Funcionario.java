package atividade;

public class Funcionario {
	private String nome;
	private double salario;
	
	public Funcionario(String nome, double salario) {
		this.nome = nome;
		this.salario = salario;
	}
	
	public String getNome() {
		return this.nome;
	}
	
	public double getSalario() {
		return this.salario;
	}
	public void Salario(double salario) {
		if(salario >= 0) {
			this.salario = salario;
		}
		else {
			System.out.println("O salario deve ser maior do que zero");
		}
	}
	public void aumentarsalario(double porcent) {
		if(porcent <= 0) {
			System.out.println("O percentual deve ser maior do que zero");
			return;
		}
		double aumento = (this.salario * porcent)/100;
		this.salario += aumento;
	}
	public void exibir() {
        System.out.println("Funcionário: " + nome);
        System.out.println("Salário: " + salario);
	}
}