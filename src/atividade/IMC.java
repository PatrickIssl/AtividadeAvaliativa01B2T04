package atividade;

public class IMC {
	private String nome;
	private double peso;
	private double altura;
	
	public IMC(String nome,double peso,double altura) {
		this.nome = nome;
		this.peso = peso;
		this.altura = altura;
	}
	public String getNome() {
		return this.nome;
		}
	public double getPeso() {
		return this.peso;
	}
	public double getAltura() {
		return this.altura;
	}
	
	public void setNome() {
		if(nome!=null && nome.isBlank()) {
			this.nome = nome;
			return;
		}
		else {
			System.out.println("O nome não pode ser em branco");
		}
	}
	public void setPeso() {
		if(peso > 0 ) {
			this.peso= peso;
			return;
		}
		else {
			System.out.println("O peso não pode ser menor do que 0");
		}
	}
	public void setAltura() {
		if(altura > 0 ) {
			this.altura = altura;
			return;
		}
		else {
			System.out.println("A altura não pode ser menor do que 0");
		}
	}
	public double CalcularIMC() {
		return this.peso / (this.altura * this.altura);
	}
	public String classificacao() {
		double x = this.CalcularIMC();
			if(x >= 40) {
				return "Obesidade grau 3";
			}
			else if (x >= 35) {
				return "Obesidade grau 2";
			}
			else if (x >= 30) {
				return "Obesidade grau 1";
			}
			else if (x >= 25) {
				return "acima do peso";
			}
			else if (x >= 18.5) {
				return "peso padrão";
			}
			else {
				return "abaixo do peso!";
			}
	}
}
