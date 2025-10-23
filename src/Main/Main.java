package Main;

import conta.ContaBancaria;
import atividade02.Filme;
import atividade03.Funcionario;
import atividade04.Retangulo;
import atividade05.Musica;
import atividade06.Pessoa;
import atividade07.ContaLuz;
import atividade08.BicicletaAlugada;
import atividade09.ProdutoEstoque;
import atividade10.Temperatura;

public class Main {
    public static void main(String[] args) {

        // ===== ATIVIDADE 1: Conta Bancária =====
        System.out.println("\n=== Atividade 1: Conta Bancária ===");
        ContaBancaria conta = new ContaBancaria("Mateus", 500);
        conta.depositar(200);
        conta.sacar(100);
        conta.sacar(50);
        System.out.println("Titular: " + conta.getTitular());
        System.out.println("Saldo final: R$ " + conta.getSaldo());

        // ===== ATIVIDADE 2: Filme =====
        System.out.println("\n=== Atividade 2: Filme ===");
        Filme f1 = new Filme("Interestelar", 4.8);
        Filme f2 = new Filme("", 6.0);
        f1.exibir();
        f2.exibir();

        // ===== ATIVIDADE 3: Funcionário =====
        System.out.println("\n=== Atividade 3: Funcionário ===");
        Funcionario func = new Funcionario("Ana", 2500);
        func.exibir();
        func.aumentarSalario(10);
        func.exibir();

        // ===== ATIVIDADE 4: Retângulo =====
        System.out.println("\n=== Atividade 4: Retângulo ===");
        Retangulo r = new Retangulo(5, 3);
        r.exibir();

        // ===== ATIVIDADE 5: Música =====
        System.out.println("\n=== Atividade 5: Música ===");
        Musica m1 = new Musica("Haverá Sinais", 354);
        Musica m2 = new Musica("", -40);
        m1.exibir();
        m2.exibir();

        // ===== ATIVIDADE 6: Pessoa (IMC) =====
        System.out.println("\n=== Atividade 6: Pessoa (IMC) ===");
        Pessoa p1 = new Pessoa("João", 80, 1.75);
        Pessoa p2 = new Pessoa("", -70, 0);
        p1.exibir();
        p2.exibir();

        // ===== ATIVIDADE 7: Conta de Luz =====
        System.out.println("\n=== Atividade 7: Conta de Luz ===");
        ContaLuz c1 = new ContaLuz(230, 0.89);
        ContaLuz c2 = new ContaLuz(-50, -1.2);
        c1.exibir();
        c2.exibir();

        // ===== ATIVIDADE 8: Aluguel de Bicicleta =====
        System.out.println("\n=== Atividade 8: Aluguel de Bicicleta ===");
        BicicletaAlugada bike = new BicicletaAlugada(3, 7.5);
        System.out.println("Valor total do aluguel: R$ " + bike.calcularValor());

        // ===== ATIVIDADE 9: Produto Estocado =====
        System.out.println("\n=== Atividade 9: Produto em Estoque ===");
        ProdutoEstoque produto = new ProdutoEstoque("Mouse Gamer", 10);
        produto.exibir();
        produto.adicionarEstoque(5);
        produto.exibir();
        produto.removerEstoque(3);
        produto.exibir();

        // ===== ATIVIDADE 10: Temperatura =====
        System.out.println("\n=== Atividade 10: Temperatura ===");
        Temperatura t1 = new Temperatura(25);
        t1.exibir();
    }
}
