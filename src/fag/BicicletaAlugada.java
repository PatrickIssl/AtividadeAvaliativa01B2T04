package fag;

public class BicicletaAlugada {
	 private int horas;
	    private double valorHora;

	    public BicicletaAlugada(int horas, double valorHora) {
	        if (horas < 1) {
	            throw new IllegalArgumentException("As horas devem ser no mínimo 1.");
	        }
	        if (valorHora <= 0) {
	            throw new IllegalArgumentException("O valor por hora deve ser maior que zero.");
	        }
	        this.horas = horas;
	        this.valorHora = valorHora;
	    }

	    public double calcularValor() {
	        return horas * valorHora;
	    }

}
