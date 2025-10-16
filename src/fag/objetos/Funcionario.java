package fag.objetos;

public class Funcionario {

	private String nome;
	private double salario;
	
	// CONSTRUTOR
	public Funcionario(String nome, double salario) {
		setNome(nome);
		setSalario(salario);
	
	}

	// GETTERS E SETTERS
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		
        if (nome != null && !nome.isBlank()) {
            this.nome = nome;
        } else {
            throw new IllegalArgumentException("O nome não pode ser vazio.");
        }
        
	}

	public double getSalario() {
		return salario;
	}

	public void setSalario(double salario) {
		
		if (salario >= 0) {
            this.salario = salario;
        } else {
            throw new IllegalArgumentException("O salário não pode ser negativo.");
        }
		
	}
	
	// METODOS
	
	public void aumentarSalario(double percentual) {
		if (percentual > 0) {
			salario += salario * (percentual/100);
		} else {
			throw new IllegalArgumentException("A porcentagem não pode ser menor que 0.");
		}
	}
	
    public void exibir() {
        System.out.println("Funcionário: " + nome);
        System.out.println("Salário: " + salario);
        
    }

	
}
