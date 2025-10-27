import java.util.Scanner;

public class Temperatura {
    private double celsius;

    public Temperatura() {}

    public Temperatura(double celsius) {
        setCelsius(celsius);
    }

    public double getCelsius() {
        return celsius;
    }

    public void setCelsius(double celsius) {
        if (celsius < -273.15) {
            System.out.println(" Temperatura não pode ser menor que -273.15°C (zero absoluto)!");
            this.celsius = -273.15; 
            return;
        }
        this.celsius = celsius;
    }

    public double paraFahrenheit() {
        return (celsius * 9.0 / 5.0) + 32.0;
    }

    public double paraKelvin() {
        return celsius + 273.15;
    }

    public void exibir() {
        if (celsius < -273.15) {
            System.out.println("Temperatura inválida (abaixo do zero absoluto).");
            return;
        }
        System.out.printf("Celsius:    %.2f °C%n", celsius);
        System.out.printf("Fahrenheit: %.2f °F%n", paraFahrenheit());
        System.out.printf("Kelvin:     %.2f K%n", paraKelvin());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== CONVERSOR DE TEMPERATURA ===");
        System.out.print("Digite a temperatura em Celsius: ");
        String input = sc.nextLine();

        Temperatura temp = new Temperatura();

        try {
            double valor = Double.parseDouble(input);
            temp.setCelsius(valor);
        } catch (NumberFormatException e) {
            System.out.println(" Digite um número válido!");
        }

        System.out.println("\n=== RESULTADO ===");
        temp.exibir();

        sc.close();
    }
}