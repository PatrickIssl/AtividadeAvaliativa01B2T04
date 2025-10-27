package AtividadeOito;

public class Bicicleta {
    private int horas;
    private double precoHora;

    public Bicicleta(int horas, double preco) {
        this.horas = horas;
        this.precoHora = preco;
    }

    public int pegaHoras() {
        return this.horas;
    }

    public double pegaPrecoHora() {
        return this.precoHora;
    }

    public void mudaHoras(int novaQuantidade) {
        if (novaQuantidade >= 1) {
            this.horas = novaQuantidade;
        } else {
            System.out.println("Tem que ser pelo menos 1 hora");
        }
    }

    public void mudaPrecoHora(double novoPreco) {
        if (novoPreco > 0) {
            this.precoHora = novoPreco;
        } else {
            System.out.println("Preço tem que ser maior que zero");
        }
    }

    public double calculaTotal() {
        return this.horas * this.precoHora;
    }
}

