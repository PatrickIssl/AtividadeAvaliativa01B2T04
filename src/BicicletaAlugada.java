package trabaioTop;

public class BicicletaAlugada {
    private int horas;
    private double valorHora;

    public BicicletaAlugada(int horas, double valorHora) {
        setHoras(horas);
        setValorHora(valorHora);
    }

    public void setHoras(int horas) {
        if (horas < 1)
            throw new IllegalArgumentException("Horas deve ser no mínimo 1.");
        this.horas = horas;
    }

    public void setValorHora(double valorHora) {
        if (valorHora <= 0)
            throw new IllegalArgumentException("Valor por hora deve ser positivo.");
        this.valorHora = valorHora;
    }

    public double calcularValor() {
        return horas * valorHora;
    }
}
