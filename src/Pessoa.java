package trabaioTop;

public class Pessoa {
    private String nome;
    private double peso;
    private double altura;

    public Pessoa(String nome, double peso, double altura) {
        setNome(nome);
        setPeso(peso);
        setAltura(altura);
    }

    public String getNome() { return nome; }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty())
            throw new IllegalArgumentException("Nome não pode ser vazio.");
        this.nome = nome;
    }

    public double getPeso() { return peso; }

    public void setPeso(double peso) {
        if (peso <= 0)
            throw new IllegalArgumentException("Peso deve ser positivo.");
        this.peso = peso;
    }

    public double getAltura() { return altura; }

    public void setAltura(double altura) {
        if (altura <= 0)
            throw new IllegalArgumentException("Altura deve ser positiva.");
        this.altura = altura;
    }

    public double calcularIMC() {
        return peso / (altura * altura);
    }

    public String classificacaoIMC() {
        double imc = calcularIMC();
        if (imc < 18.5) return "Abaixo do peso";
        if (imc < 25) return "Normal";
        if (imc < 30) return "Sobrepeso";
        if (imc < 35) return "Obesidade I";
        if (imc < 40) return "Obesidade II";
        return "Obesidade III";
    }
}
