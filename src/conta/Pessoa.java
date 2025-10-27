package conta;

public class Pessoa {
	private String nome;
	private double peso;
	private double altura;
	
	public Pessoa (String nome, double peso, double altura ) {
		setNome(nome);
		setPeso(peso);
		setAltura (altura);
	}
	public void setNome (String nome ) {
		if( nome == null) {
			System.out.println("O nome não pode ser vazio.");
		} else {
			this.nome = nome;
		}
	}
	public void setPeso (double peso) {
		if (peso <=0) {
			System.out.println ("O peso deve ser maior que zero.");
		} else {
			this.peso = peso;
		}
	}
	public void setAltura(double altura) {
		if (altura <=0) {
			System.out.println ("A altura deve ser maior que zero.");
		} else {
			this.altura = altura;
		}
	}
	public double calcularIMC() {
		return peso / (altura * altura);
	}
	public String classificacaoIMC() {
		double imc = calcularIMC();
		if(imc < 18.5) return "Abaixo do peso";
	    else if (imc < 24.9) return "Normal";
	    else if (imc < 29.9) return "Sobrepeso";
	    else if (imc < 34.9) return "Obesidade grau 1";
	    else if (imc < 39.9) return "Obesidade grau 2";
	    else return "Obesidade grau 3";
	}
	
}
