package fag.objetos;

public class Funcionario {
	private String nome;
	private double salario;

	public Funcionario() {
	}

	public Funcionario(String nome, double salario) {
		setNome(nome);
		setSalario(salario);
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		if (nome == null || nome.isBlank()) {
			System.out.println("Erro: o nome do funcionário não pode ser vazio ou em branco.");
		} else {
			this.nome = nome;
		}
	}

	public double getSalario() {
		return salario;
	}

	public void setSalario(double salario) {
		if (salario < 0) {
			System.out.println("Erro: o salário não pode ser negativo.");
		} else {
			this.salario = salario;
		}
	}

	public void aumentarSalario(double percentual) {
		if (percentual > 0) {
			double aumento = salario * (percentual / 100);
			salario += aumento;
			System.out.println("Salário aumentado em " + percentual + "% (+" + aumento + ")");
		} else {
			System.out.println("Erro: o percentual de aumento deve ser positivo.");
		}
	}
}
