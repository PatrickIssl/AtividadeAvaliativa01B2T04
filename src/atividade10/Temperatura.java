package atividade10;

public class Temperatura {
    private double celsius;

    public Temperatura(double celsius) {
        setCelsius(celsius);
    }

    public double getCelsius() {
        return celsius;
    }

    public void setCelsius(double celsius) {
        if (celsius < -273.15) {
            throw new IllegalArgumentException("A temperatura não pode ser menor que -273.15°C (zero absoluto).");
        }
        this.celsius = celsius;
    }

    public double paraFahrenheit() {
        return (celsius * 9 / 5) + 32;
    }

    public double paraKelvin() {
        return celsius + 273.15;
    }

    public void exibir() {
        System.out.printf("Temperatura: %.2f°C | %.2f°F | %.2fK%n",
                celsius, paraFahrenheit(), paraKelvin());
    }
}
