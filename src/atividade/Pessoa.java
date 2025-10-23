package atividade;

public class Pessoa {
	private String nome;
	private double peso;
	private double altura;

	public String getNome() {
		return nome;
	}

	public double getPeso() {
		return peso;
	}

	public double getAltura() {
		return altura;
	}

	public void setNome(String nome) {
		if ( !nome.trim().isEmpty() || nome != null ) {
			this.nome = nome;
		}
	}

	public void setPeso(double peso) {
		if (peso > 0) {
			this.peso = peso;
		} 
	}

	public void setAltura(double altura) {
		if (altura > 0) {
			this.altura = altura;
		}
	}

	public double calcularIMC() {
		return this.peso / (this.altura * this.altura);
	}

	public String classificacaoIMC() {
		double imc = calcularIMC();
		if (imc < 18.5)
			return "Abaixo do peso";
		else if (imc < 24.9)
			return "Normal";
		else if (imc < 29.9)
			return "Sobrepeso";
		else
			return "Obesidade";
	}
}