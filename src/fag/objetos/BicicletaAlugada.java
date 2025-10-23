package fag.objetos;

public class BicicletaAlugada {
    private int horas;
    private double valorHora;

    public BicicletaAlugada(int horas, double valorHora) {
        if (horas >= 1 && valorHora > 0) {
            this.horas = horas;
            this.valorHora = valorHora;
        } else {
            System.out.println("Hora ou valor invalido");
        }
    }

    public double calcularValor() {
        return horas * valorHora;
    }
}