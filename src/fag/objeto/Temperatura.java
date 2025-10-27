package fag.objeto;

public class Temperatura {
    private double celsius;
    private static final double ZERO_ABSOLUTO_CELSIUS = -273.15;

    public Temperatura(double celsius) {
        if (celsius < ZERO_ABSOLUTO_CELSIUS) {
            throw new IllegalArgumentException("A temperatura não pode ser menor que o zero absoluto (" + ZERO_ABSOLUTO_CELSIUS + "°C).");
        }
        this.celsius = celsius;
    }

    public double paraFahrenheit() {
        return (this.celsius * 9.0 / 5.0) + 32.0;
    }

    public double paraKelvin() {
        return this.celsius + 273.15;
    }

    public double getCelsius() {
        return this.celsius;
    }
}
