package atividade08;

public class BicicletaAlugada {
    private int horas;
    private double valorHora;

    public BicicletaAlugada(int horas, double valorHora) {
        setHoras(horas);
        setValorHora(valorHora);
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        if (horas < 1) {
            throw new IllegalArgumentException("As horas devem ser no mínimo 1.");
        }
        this.horas = horas;
    }

    public double getValorHora() {
        return valorHora;
    }

    public void setValorHora(double valorHora) {
        if (valorHora <= 0) {
            throw new IllegalArgumentException("O valor por hora deve ser maior que zero.");
        }
        this.valorHora = valorHora;
    }

    public double calcularValor() {
        return horas * valorHora;
    }
}
