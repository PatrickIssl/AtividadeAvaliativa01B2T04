package conta;

public class BicicletaAlugada {
	private int horas;
	private double valorHora;
	public BicicletaAlugada (int horas, double valorHora) {
		setHoras(horas);
		setValorHora(valorHora);
	}
	public void setHoras(int horas) {
		if(horas < 1) {
			System.out.println("As horas devem ser no mínimo 1.");
		} else {
			this.horas = horas;
		}
	}
	public void setValorHora (double valorHora) {
		if (valorHora <=0) {
			System.out.println("O valor por hora deve ser maior que zero.");
		} else {
			this.valorHora = valorHora;
		}
	}
	public double calcularValor() {
		return horas * valorHora;
	}
}
