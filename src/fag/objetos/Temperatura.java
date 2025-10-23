package fag.objetos;

public class Temperatura {
    private double cs;

    public Temperatura(double celsius) {
        if (celsius >= -273.15) {
            this.cs = celsius;
        } else {
            System.out.println("Temperatura abaixo do zero absoluto.");
        }
    }

    public double paraFahrenheit() {
        return (cs * 9 / 5) + 32;
    }

    public double paraKelvin() {
        return cs + 273.15;
    }

    public double getCelsius() {
        return cs;
    }
}