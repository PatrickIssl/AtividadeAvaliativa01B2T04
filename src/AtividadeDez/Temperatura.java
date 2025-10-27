package AtividadeDez;

public class Temperatura {
    private double celsius;

    public Temperatura(double graus) {
        this.celsius = graus;
    }

    public double pegaTemperatura() {
        return this.celsius;
    }

    public void mudaTemperatura(double novaTemp) {
        if (novaTemp >= -273.15) {
            this.celsius = novaTemp;
        } else {
            System.out.println("Temperatura abaixo de zero não pode");
        }
    }

    public double convertePraFahrenheit() {
        return (this.celsius * 9/5) + 32;
    }

    public double convertePraKelvin() {
        return this.celsius + 273.15;
    }
}
