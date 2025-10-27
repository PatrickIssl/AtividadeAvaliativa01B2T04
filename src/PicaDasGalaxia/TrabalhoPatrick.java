package PicaDasGalaxia;

public class TrabalhoPatrick {
    public static void main(String[] args) {
        System.out.println("-=-= TRABALHO PATRICK =-=-\n");

        // 1. Conta Bancária
        System.out.println("1. CONTA BANCARIA");
        ContaBancaria conta = new ContaBancaria("Raphael Gomes", 1000.0);
        conta.depositar(500.0);
        conta.sacar(200.0);
        System.out.println("saldo final: R$ " + conta.consultarSaldo());
        System.out.println();

        // 2. Filme
        System.out.println("2.  FILMES");
        Filme filme1 = new Filme("Tropa de elite", 4.8);
        Filme filme2 = new Filme("IInterestelar", 4.7);
        filme1.exibir();
        filme2.exibir();
        System.out.println();

        // 3. Funcionário
        System.out.println("3. FUNCIONARIO");
        Funcionario func = new Funcionario("Travis Pastrana", 3000.0);
        System.out.println("Salário antes: R$ " + func.consultarSalario());
        func.aumentarSalario(15.0);
        System.out.println("Salariio apos aumento:R$ " + func.consultarSalario());
        System.out.println();

        // 4. Retângulo
        System.out.println("4. RETANGULO");
        Retangulo ret = new Retangulo(5.0, 3.0);
        System.out.println("Area: " + ret.area());
        System.out.println("Periimetro; " + ret.perimetro());
        System.out.println();

        // 5. Música
        System.out.println("5. MUSICAS");
        Musica musica1 = new Musica("Evidencias", 354);
        Musica musica2 = new Musica("Back in Black", 183);
        System.out.println(musica1.consultarTitulo() + " - " + musica1.formatarDuracao());
        System.out.println(musica2.consultarTitulo() + " - " + musica2.formatarDuracao());
        System.out.println();

        // 6. Pessoa (IMC)
        System.out.println("6. PESSOA _ IMC");
        Pessoa pessoa = new Pessoa("Sandro Curio' ", 75.0, 1.75);
        System.out.println("IMC: " + pessoa.calcularIMC());
        System.out.println("Classificacao: " + pessoa.classificacaoIMC());
        System.out.println();

        // 9. Produto Estocado
        System.out.println("9. PRODUTO EM ESTOQUE");
        ProdutoEstoque produto = new ProdutoEstoque("notebook.", 10);
        produto.adicionarEstoque(5);
        produto.removerEstoque(3);
        System.out.println("Quantidade fiinal: " + produto.consultarQuantidade() + " unidades");
        System.out.println();

        System.out.println("=-=- FIM DO PROGRAMA -=-=");
    }
}
