package fag.objetos;

public class ContaLuz {
    private double consumoKwh;
    private double valorKwh;
    public ContaLuz(double consumoKwh, double valorKwh) {
        if (consumoKwh > 0 && valorKwh > 0) {
            this.consumoKwh = consumoKwh;
            this.valorKwh = valorKwh;
        } else {
            System.out.println("Consumo e valor por kWh devem ser maiores que 0.");
        }
    }
    public double getConsumoKwh() {
        return consumoKwh;
    }
    
     public double getValorKwh() {
        return valorKwh;
    }
    
    public double calcularValorTotal() {
        return consumoKwh * valorKwh;
    }  
}