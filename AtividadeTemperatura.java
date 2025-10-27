import java.util.Scanner;

public class AtividadeTemperatura {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite a temperatura em Celsius: ");
        double celsius = entrada.nextDouble();

        Temperatura temp = new Temperatura(celsius);

        System.out.printf("\nTemperatura em Celsius: %.2f °C\n", temp.getCelsius());
        System.out.printf("Temperatura em Fahrenheit: %.2f °F\n", temp.paraFahrenheit());
        System.out.printf("Temperatura em Kelvin: %.2f K\n", temp.paraKelvin());

        entrada.close();
    }
}

class Temperatura {
    private double celsius;

    public Temperatura(double celsius) {
        setCelsius(celsius);
    }

    public void setCelsius(double celsius) {
        if (celsius < -273.15) {
            this.celsius = -273.15;
            System.out.println("Valor inválido! Ajustado para o zero absoluto (-273.15°C).");
        } else {
            this.celsius = celsius;
        }
    }

    public double getCelsius() {
        return celsius;
    }

    public double paraFahrenheit() {
        return (celsius * 9 / 5) + 32;
    }

    public double paraKelvin() {
        return celsius + 273.15;
    }
}
