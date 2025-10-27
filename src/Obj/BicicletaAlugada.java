package Obj;

public class BicicletaAlugada {
    private int horas;
    private double valorHora;

    public BicicletaAlugada(int horas, double valorHora) {
        setHoras(horas);
        setValorHora(valorHora);
    }

    public int getHoras() { return horas; }

    public void setHoras(int horas) {
        if (horas < 1)
            System.out.println("Horas inválidas.");
        else this.horas = horas;
    }

    public double getValorHora() { return valorHora; }

    public void setValorHora(double valorHora) {
        if (valorHora <= 0)
            System.out.println("Valor por hora inválido.");
        else this.valorHora = valorHora;
    }

    public double calcularValor() {
        return horas * valorHora;
    }
}

