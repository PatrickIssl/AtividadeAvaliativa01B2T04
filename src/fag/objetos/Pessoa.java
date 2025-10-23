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
		if (nome == null || nome.isBlank()) {
			System.out.println("Erro: o nome não pode ser vazio ou em branco.");
		} else {
			this.nome = nome;
		}
	}

	public double getPeso() {
		return peso;
	}

	public void setPeso(double peso) {
		if (peso <= 0) {
			System.out.println("Erro: o peso deve ser maior que 0.");
		} else {
			this.peso = peso;
		}
	}

	public double getAltura() {
		return altura;
	}

	public void setAltura(double altura) {
		if (altura <= 0) {
			System.out.println("Erro: a altura deve ser maior que 0.");
		} else {
			this.altura = altura;
		}
	}

	public double calcularIMC() {
		return peso / (altura * altura);
	}

	public String classificacaoIMC() {
		double imc = calcularIMC();

		if (imc < 18.5) {
			return "Magreza";
		} else if (imc < 24.9) {
			return "Normal";
		} else if (imc < 29.9) {
			return "Sobrepeso";
		} else if (imc < 39.9) {
			return "Obesidade";
		} else {
			return "Obesidade Grave";
		}
	}
}
