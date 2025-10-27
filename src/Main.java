package trabaioTop;

public class Main {
    public static void main(String[] args) {
        
        System.out.println("=== 1. Conta Bancaria ===");
        ContaBancaria conta = new ContaBancaria("João", 500);
        conta.depositar(200);
        conta.sacar(100);
        System.out.println("Saldo final: " + conta.getSaldo());
        System.out.println();

        System.out.println("=== 2. Filme ===");
        Filme f1 = new Filme("Matrix", 4.8);
        Filme f2 = new Filme("Avatar", 4.2);
        f1.exibir();
        f2.exibir();
        System.out.println();

        System.out.println("=== 3. Funcionario ===");
        Funcionario func = new Funcionario("Maria", 1500);
        System.out.println("Salário antes: " + func.getSalario());
        func.aumentarSalario(10);
        System.out.println("Salário depois: " + func.getSalario());
        System.out.println();

        System.out.println("=== 4. Retangulo ===");
        Retangulo r = new Retangulo(5, 3);
        System.out.println("Área: " + r.area());
        System.out.println("Perímetro: " + r.perimetro());
        System.out.println();

        System.out.println("=== 5. Musica ===");
        Musica m1 = new Musica("Imagine", 183);
        Musica m2 = new Musica("Hey Jude", 431);
        System.out.println(m1.getTitulo() + " - " + m1.formatarDuracao());
        System.out.println(m2.getTitulo() + " - " + m2.formatarDuracao());
        System.out.println();

        System.out.println("=== 6. Pessoa (IMC) ===");
        Pessoa p = new Pessoa("Lucas", 70, 1.75);
        System.out.println("IMC: " + p.calcularIMC());
        System.out.println("Classificação: " + p.classificacaoIMC());
        System.out.println();

        System.out.println("=== 7. Conta de Luz ===");
        ContaLuz cl = new ContaLuz(150, 0.75);
        System.out.println("Valor a pagar: R$ " + cl.calcularValorTotal());
        System.out.println();

        System.out.println("=== 8. Bicicleta Alugada ===");
        BicicletaAlugada bike = new BicicletaAlugada(3, 15);
        System.out.println("Valor do aluguel: R$ " + bike.calcularValor());
        System.out.println();

        System.out.println("=== 9. Produto em Estoque ===");
        ProdutoEstoque prod = new ProdutoEstoque("Caneta", 10);
        prod.adicionarEstoque(5);
        prod.removerEstoque(3);
        System.out.println("Quantidade final: " + prod.getQuantidade());
        System.out.println();

        System.out.println("=== 10. Temperatura ===");
        Temperatura temp = new Temperatura(25);
        System.out.println("Celsius: " + temp.getCelsius());
        System.out.println("Fahrenheit: " + temp.paraFahrenheit());
        System.out.println("Kelvin: " + temp.paraKelvin());
    }
}
