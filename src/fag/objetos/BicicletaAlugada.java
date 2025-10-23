package fag.objetos;

public class BicicletaAlugada {
	private int horas;
	private double valorHora;

	public BicicletaAlugada() {
	}

	public BicicletaAlugada(int horas, double valorHora) {
		setHoras(horas);
		setValorHora(valorHora);
	}

	public int getHoras() {
		return horas;
	}

	public void setHoras(int horas) {
		if (horas < 1) {
			System.out.println("Erro: a quantidade de horas deve ser pelo menos 1.");
		} else {
			this.horas = horas;
		}
	}

	public double getValorHora() {
		return valorHora;
	}

	public void setValorHora(double valorHora) {
		if (valorHora <= 0) {
			System.out.println("Erro: o valor por hora deve ser maior que 0.");
		} else {
			this.valorHora = valorHora;
		}
	}

	public double calcularValor() {
		return horas * valorHora;
	}
}
