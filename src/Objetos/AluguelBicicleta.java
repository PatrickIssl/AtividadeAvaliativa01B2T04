package Objetos;

public class AluguelBicicleta {
	    private int horas;
	    private double valorHora;

	    public AluguelBicicleta(int horas, double valorHora) {
	        setHoras(horas);
	        setValorHora(valorHora);
	    }

	    public void setHoras(int horas) {
	        if (horas >= 1) this.horas = horas;
	        else System.out.println("Horas inválidas!");
	    }

	    public void setValorHora(double valorHora) {
	        if (valorHora > 0) this.valorHora = valorHora;
	        else System.out.println("Valor inválido!");
	    }

	    public double calcularValor() {
	        return horas * valorHora;
	    }

}
