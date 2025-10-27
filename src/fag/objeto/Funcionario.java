package fag.objeto;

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
	        if (nome == null || nome.trim().isEmpty()) {
	        	System.out.println ("O nome não pode ser vazio.");
	        }
	        this.nome = nome;
	    }

	    public double getSalario() {
	        return salario;
	    }

	    public void setSalario(double salario) {
	        if (salario < 0) {
	        	System.out.println ("O salário deve ser maior ou igual a 0.");
	        }
	        this.salario = salario;
	    }

	    public void aumentarSalario(double percentual) {
	        if (percentual < 0) {
	            System.out.println("Percentual inválido!");
	            return;
	        }
	        salario += salario * (percentual / 100);
	        System.out.println("Salário aumentado em " + percentual + "%!");
	    }
	}

