package FernandoFolador;

public class Pessoa {

	 private String nome;
	    private double peso;
	    private double altura;

	    public Pessoa(String nome, double peso, double altura) {
	        setNome(nome);
	        setPeso(peso);
	        setAltura(altura);
	    }

	    public double calcularIMC() {
	        return peso / (altura * altura);
	    }

	    public String classificacaoIMC() {
	        double imc = calcularIMC();
	        if (imc < 18.5) return "Abaixo do peso";
	        else if (imc < 25) return "Normal";
	        else if (imc < 30) return "Sobrepeso";
	        else return "Obesidade";
	    }

	    public void setNome(String nome) {
	        if (nome != null && !nome.isEmpty()) this.nome = nome;
	    }

	    public void setPeso(double peso) {
	        if (peso > 0) this.peso = peso;
	    }

	    public void setAltura(double altura) {
	        if (altura > 0) this.altura = altura;
	    }
}
