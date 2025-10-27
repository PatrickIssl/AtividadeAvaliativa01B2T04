package fag.objeto;

public class Bicicleta{
    private int horas;
    private double valorHora;

    public Bicicleta(int horas, double valorHora) {
        if (horas < 1) {
            throw new IllegalArgumentException("Horas devem ser 1 ou mais.");
        }
        if (valorHora <= 0) {
            throw new IllegalArgumentException("Valor por hora deve ser maior que 0.");
        }
        this.horas = horas;
        this.valorHora = valorHora;
    }

    public double calcularValor() {
        return horas * valorHora;
    }

    public int getHoras() { return horas; }
    public double getValorHora() { return valorHora; }
}
