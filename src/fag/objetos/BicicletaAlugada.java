package fag.objetos;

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
        if (horas >= 1) {
            this.horas = horas; } 
        else {
            System.out.printf("Tempo inválido!"); }
    }

    public double getValorHora() {
        return valorHora;
    }

    public void setValorHora(double valorHora) {
        if (valorHora > 0) {
            this.valorHora = valorHora; } 
        else {
            System.out.printf("Valor inválido!"); }
    }

    public double calcularValor() {
        return horas * valorHora;
    }

    public void exibir() {
        System.out.printf("\nBicicleta Alugada: %d horas x R$ %.2f \nValor final: R$ %.2f",horas, valorHora, calcularValor());
    }
}
