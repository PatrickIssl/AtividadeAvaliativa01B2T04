package conta;

public class Funcionario {
	private String nome;
	private double salario;
	
	public Funcionario(String nome, double salario ) {
		setNome(nome);
		setSalario(salario);
	}
	public void setNome (String nome) {
		if (nome == null) {
			System.out.println("O nome não pode ser vazio.");
		} else {
			this.nome = nome;
		}
	}
	public String getNome() {
		return nome;
	}
	public void setSalario(double salario) {
			if (salario < 0) {
				System.out.println("O salário não pode ser negativo.");
			} else {
				this.salario = salario;
			}
	}
	public double getSalario() {
		return salario;
	}
	public void aumentarSalario(double percentual) {
		if (percentual <= 0) {
			System.out.println("O percentual deve ser positivo.");
		} else {
			salario += salario * (percentual / 100);
			System.out.println("Salário aumentado em " + percentual + "%.");
		}
	}
}
