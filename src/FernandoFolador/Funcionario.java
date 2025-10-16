package FernandoFolador;

public class Funcionario {

	 private String nome;
	    private double salario;

	    public Funcionario(String nome, double salario) {
	        setNome(nome);
	        setSalario(salario);
	    }

	    public void aumentarSalario(double percentual) {
	        if (percentual > 0) {
	            salario += salario * (percentual / 100);
	        }
	    }

	    public void setNome(String nome) {
	        if (nome != null && !nome.isEmpty()) this.nome = nome;
	    }

	    public void setSalario(double salario) {
	        if (salario >= 0) this.salario = salario;
	    }

	    public double getSalario() {
	        return salario;
	    }
}
