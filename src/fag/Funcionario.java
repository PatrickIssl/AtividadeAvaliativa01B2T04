package fag;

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
	        if (nome != null && !nome.isBlank()) {
	            this.nome = nome;
	        } else {
	            System.out.println("Erro: o nome não pode ser vazio!");
	            this.nome = "Sem nome";
	        }
	    }

	    public double getSalario() {
	        return salario;
	    }

	    public void setSalario(double salario) {
	        if (salario >= 0) {
	            this.salario = salario;
	        } else {
	            System.out.println("Erro: o salário não pode ser negativo!");
	            this.salario = 0;
	        }
	    }

	    public void aumentarSalario(double percentual) {
	        if (percentual > 0) {
	            double aumento = salario * (percentual / 100);
	            salario += aumento;
	            System.out.printf("Salário aumentado em %.1f%% (R$%.2f a mais)%n", percentual, aumento);
	        } else {
	            System.out.println("Erro: o percentual deve ser positivo!");
	        }
	    }

	    public void exibir() {
	        System.out.printf("Funcionário: %s | Salário: R$ %.2f%n", nome, salario);
	    }
	}


