package AtividadeSete;

public class ContaLuz {
    private double consumo;
    private double valorUnitario;

    public ContaLuz(double consumo, double valor) {
        this.consumo = consumo;
        this.valorUnitario = valor;
    }

    public double verConsumo() {
        return this.consumo;
    }

    public double verValorUnitario() {
        return this.valorUnitario;
    }

    public void mudarConsumo(double novoConsumo) {
        if (novoConsumo > 0) {
            this.consumo = novoConsumo;
        } else {
            System.out.println("Consumo não pode ser negativo");
        }
    }

    public void mudarValorUnitario(double novoValor) {
        if (novoValor > 0) {
            this.valorUnitario = novoValor;
        } else {
            System.out.println("Valor da energia não pode ser negativo");
        }
    }

    public double calcularTotal() {
        return this.consumo * this.valorUnitario;
    }
}
