package fag.objetos;

public class Temperatura {
	private double celsius;

	public Temperatura() {
	}

	public Temperatura(double celsius) {
		setCelsius(celsius);
	}

	public double getCelsius() {
		return celsius;
	}

	public void setCelsius(double celsius) {
		if (celsius < -273.15) {
			System.out.println("Erro: a temperatura não pode ser menor que -273.15°C (zero absoluto).");
		} else {
			this.celsius = celsius;
		}
	}

	public double paraFahrenheit() {
		return (celsius * 9 / 5) + 32;
	}

	public double paraKelvin() {
		return celsius + 273.15;
	}
}
