package atividade01T02;

public class Principal {
    public static void main(String[] args) {
        contaBancaria();
        filme();
        funcionario();
        retangulo();
        musica();
        pessoa();
        contaLuz();
        bicicletaAluguel();
        produtoEstoque();
        temperatura();
    }

    public static void contaBancaria() {
        ContaBancaria conta = new ContaBancaria("Thiago", 1000);
        conta.depositar(200);
        conta.sacar(100);
        System.out.println("Titular: " + conta.getTitular());
        System.out.println("Saldo: " + conta.getSaldo());
    }

    public static void filme() {
        Filme filme1 = new Filme("Centopeia Humana", 4);
        Filme filme2 = new Filme("1000 Maneiras De Pegar Na Pistola", 5);
        filme1.exibir();
        filme2.exibir();
    }

    public static void funcionario() {
        Funcionario fnc = new Funcionario("Thiago", 1500);
        fnc.exibir();
        fnc.aumentarSalario(10);
        fnc.exibir();
    }

    public static void retangulo() {
        Retangulo rtg = new Retangulo(20, 5);
        rtg.area();
        rtg.perimetro();
    }

    public static void musica() {
        Musica m1 = new Musica("Fire in the Flames", 236);
        Musica m2 = new Musica("Paranoid", 267);
        m1.ajustarMusica();
        m2.ajustarMusica();
    }

    public static void pessoa() {
        Pessoa imc = new Pessoa(91.0, 1.83, "Judas");
        System.out.println("IMC: " + imc.calculaIMC());
        imc.classificacaoIMC();
    }

    public static void contaLuz() {
        ContaLuz cta = new ContaLuz(10.0, 2.2);
        cta.calcularValorTotal();
    }

    public static void bicicletaAluguel() {
        BicicletaAlugada bct = new BicicletaAlugada(10, 2.2);
        bct.calcularValor();
    }

    public static void produtoEstoque() {
        ProdutoEstoque pdt = new ProdutoEstoque(10, "Thiago");
        pdt.adicionarEstoque(6);
        pdt.removerEstoque(3);
    }

    public static void temperatura() {
        Temperatura tmp = new Temperatura(25);
        tmp.mostrarConversoes();
    }
}
