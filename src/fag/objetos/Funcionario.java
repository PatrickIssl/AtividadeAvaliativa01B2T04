package fag.objetos;

public class Funcionario {
	private String nome;
	private double salario;
	
	public Funcionario(String nome, double salario) {
		SetNome(nome);
		SetSalario(salario);
	}
	
	public String GetNome() {
		return this.nome;
	}
	public void SetNome(String nome) {
		if (!nome.isBlank()) {
			this.nome = nome;
		}
	}
	
	public double GetSalario() {
		return this.salario;
	}
	public void SetSalario(double salario) {
		if (salario >= 0) {
			this.salario = salario;
		}
	}
	
	public void aumentarsalario(double percentual) {
		this.salario = this.salario + (this.salario * (percentual / 100));
	}
}