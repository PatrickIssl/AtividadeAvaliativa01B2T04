package fag.objetos;

public class Temperatura {
	private double celsius;

    public Temperatura(double celsius) {
        setCelsius(celsius);
    }

    public double getCelsius() {
        return celsius;
    }

    public void setCelsius(double celsius) {
        if (celsius >= -273.15) {
            this.celsius = celsius; }
        else {
            System.out.printf("Temperatura inválida!"); }
    }

    public double paraFahrenheit() {
        return (celsius * 9.0 / 5.0) + 32.0;
    }

    public double paraKelvin() {
        return celsius + 273.15;
    }

    public void exibir() {
        System.out.printf("Temperatura: \n Celsius: %.2f °C \n Fahrenheit: %.2f °F \n Kelvin: %.2f K\n", celsius, paraFahrenheit(), paraKelvin());
    }
}
