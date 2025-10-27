package atividade;

public class Temperatura {
	private double celsius;
	
	public Temperatura(double celsius) {
		this.celsius = celsius;
		
	}
	public double getCelsius() {
		return this.celsius;
	}
	public void temperatura(double xcelsius) {
		if(xcelsius >= 273.15) {
			this.celsius = xcelsius;
			return;			
		}
		System.out.println("A temperatura não pode ser menor que o zero absoluto");
	}
	public double paraCelsius() {
		return this.celsius;
	}
	public double paraFahrenheit() {
		return (this.celsius * 9/5) + 32;
	}
	public double paraKelvin() {
		return this.celsius + 273.15;
	}
}

