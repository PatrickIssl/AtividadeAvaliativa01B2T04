package FernandoFolador;

public class ContaLuz {

	 private double consumoKwh;
	    private double valorKwh;

	    public ContaLuz(double consumoKwh, double valorKwh) {
	        if (consumoKwh > 0) this.consumoKwh = consumoKwh;
	        if (valorKwh > 0) this.valorKwh = valorKwh;
	    }

	    public double calcularValorTotal() {
	        return consumoKwh * valorKwh;
	    }
}
