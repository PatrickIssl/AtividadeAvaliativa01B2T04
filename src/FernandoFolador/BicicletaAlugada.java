package FernandoFolador;

public class BicicletaAlugada {

	  private int horas;
	    private double valorHora;

	    public BicicletaAlugada(int horas, double valorHora) {
	        if (horas >= 1) this.horas = horas;
	        if (valorHora > 0) this.valorHora = valorHora;
	    }

	    public double calcularValor() {
	        return horas * valorHora;
	    }
}
