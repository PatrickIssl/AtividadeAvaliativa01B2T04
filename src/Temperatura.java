package trabaioTop;

public class Temperatura {
    private double celsius;

    public Temperatura(double celsius) {
        setCelsius(celsius);
    }

    public void setCelsius(double celsius) {
        if (celsius < -273.15)
            throw new IllegalArgumentException("Temperatura abaixo do zero absoluto.");
        this.celsius = celsius;
    }

    public double paraFahrenheit() {
        return (celsius * 9 / 5) + 32;
    }

    public double paraKelvin() {
        return celsius + 273.15;
    }

    public double getCelsius() { return celsius; }
}
