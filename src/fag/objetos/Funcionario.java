package fag.objetos;

public class Funcionario {
	private String nome;
	private double salario;
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		if(nome!=null && !nome.isBlank()) {
		this.nome = nome;
	} else {
		System.out.println("funcionario invalido");
		}
	}	
	public double getSalario() {
		return salario;
	}
	public void setSalario(double salario) {
		if(salario>=0) {
		this.salario = salario;
	}else {
		System.out.println("salario invalido");
		}
	}	
	public double aumentarSalario(double percent) {
		return salario += (salario* percent/100);}
}
