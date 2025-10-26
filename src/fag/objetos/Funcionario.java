package fag.objetos;

public class Funcionario {
	
	private String nome;
	private double salario;
	
	public Funcionario() {
		
	}
	public Funcionario(String nome) {
		setNome(nome);
		salario = 100;
	}
	
	public String getNome() {
		return this.nome;
	}
	public void setNome(String nome) {
		if(nome != null && !nome.isBlank()) {
			this.nome = nome;
		}	
	}
	public double getSalario() {
		return this.salario;
	}
	public void setSalario(double salario) {
		if(salario >= 0) {
			this.salario = salario;
		}
	}
	public void aumentarSalario(double percentual) {
		this.salario += (this.salario * percentual)/100;
	}
	
	
	
}
