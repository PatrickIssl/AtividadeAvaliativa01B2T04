package fag.objetos;

public class Pessoa {
	
	private String nome;
	private double peso;
	private double altura;
	
	public Pessoa() {
		
	}
	public Pessoa(String nome, double peso, double altura) {
		setNome(nome);
		setPeso(peso);
		setAltura(altura);
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		if(nome != null && !nome.isBlank()) {
			this.nome = nome;
		}
	}
	public double getPeso() {
		return peso;
	}
	public void setPeso(double peso) {
		if(peso > 0) {
			this.peso = peso;
		}
	}
	public double getAltura() {
		return altura;
	}
	public void setAltura(double altura) {
		if(altura > 0) {
			this.altura = altura;
		}
	}
	
	public double retornaIMC() {
		return peso/(altura*altura);
	}
	
	public String classificacaoIMC(double imc) {
		if(imc < 18.5) {
			return "baixo peso";
		}
		else if(imc >= 18.5 && imc <= 24.9) {
			return "peso normal";
		}
		else if(imc >= 25 && imc <= 29.9) {
			return "sobre peso";
		}
		else {
			return "obesidade";
		}
	}

}


