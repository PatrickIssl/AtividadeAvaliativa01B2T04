package fag.objetos;

public class Imc {
	private String nome;
	private double peso;
	private double altura;
	
	public Imc(String nome, double peso, double altura) {
		if (nome != null && !nome.isBlank()) {
			this.nome=nome;
		}else {
			System.out.println("nome invalido");
		}
	if(peso>0 && altura >0) {
		this.peso=peso;
		this.altura=altura;
	}else {
		System.out.println("altura ou peso invalidos!");
	}}
	public double calcularIMC() {
		return peso/(altura*altura);
	}
	public String classificacaoIMC() {
		double imc = calcularIMC();
		if(imc <18.5) return "abaixo do peso";
		else if (imc < 25) return "Normal";
		else if (imc < 30) return "Sobrepeso";
		else return "Obesidade";}
}