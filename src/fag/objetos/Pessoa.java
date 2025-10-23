package fag.objetos;

public class Pessoa {
	private String nome;
	private double peso; 
	private double altura; 

	public Pessoa(String nome, double peso, double altura) {
		setNome(nome);
		setPeso(peso);
		setAltura(altura);
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		if (nome != null && !nome.isBlank()) {
			this.nome = nome; } 
		else {
			System.out.printf("Nome inválido!"); }
	}

	public double getPeso() {
		return peso;
	}

	public void setPeso(double peso) {
		if (peso > 0) {
			this.peso = peso; } 
		else {
			System.out.printf("Peso inválido!"); }
	}

	public double getAltura() {
		return altura;
	}

	public void setAltura(double altura) {
		if (altura > 0) {
			this.altura = altura; } 
		else {
			System.out.printf("Altura inválida!"); }
	}

	public double calcularIMC() {
		if (altura > 0) {
			return peso / (altura * altura);}
		else {
			return 0;
		}
	}

	public String classificacaoIMC() {
		double imc = calcularIMC();
		if (imc == 0) {
	        return "IMC inválido"; } 
		else if (imc < 18.5) {
	        return "Abaixo do peso"; } 
	    else if (imc < 25) {
	        return "Peso normal"; } 
	    else if (imc < 30) {
	        return "Sobrepeso";  } 
	    else if (imc < 35) {
	        return "Obesidade Grau I"; }
	    else if (imc < 40) {
	        return "Obesidade Grau II"; } 
	    else {
	        return "Obesidade Grau III"; }
	}

	public void exibir() {
		double imc = calcularIMC();
		System.out.printf("\nPessoa: %s \nIMC: %.2f \nClassificação: %s\n", nome, imc, classificacaoIMC());
	}
}
