package atividade01T02;

public class BicicletaAlugada {
    private int horas;
    private double valorHora;

    public BicicletaAlugada(int horas, double valorHora) {
        if (horas < 1) {
            throw new IllegalArgumentException("Horas deve ser no mínimo 1!");
        }
        if (valorHora <= 0) {
            throw new IllegalArgumentException("Valor da hora deve ser maior que zero!");
        }
        this.horas = horas;
        this.valorHora = valorHora;
    }

    public void calcularValor() {
        double resposta = horas * valorHora;
        System.out.println("Valor total do aluguel: R$" + resposta);
    }
}
