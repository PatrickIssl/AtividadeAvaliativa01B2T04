package fag.objetos;

public class Temperatura {

	private double celsius;
	
	// CONSTRUTOR
    public Temperatura(double celsius) {
        setCelsius(celsius);
    }

    // GETTERS E SETTERS
    public void setCelsius(double celsius) {
        if (celsius < -273.15) {
            throw new IllegalArgumentException("A temperatura não pode ser menor que -273.15°C (zero absoluto).");
        }
        this.celsius = celsius;
    }


    public double getCelsius() {
        return celsius;
    }

    // METODOS
    public double paraFahrenheit() {
        return (celsius * 9 / 5) + 32;
    }


    public double paraKelvin() {
        return celsius + 273.15;
    }
	
}
