package fag;

import fag.objetos.ContaBancaria;
import fag.objetos.Filme;
import fag.objetos.Funcionario;
import fag.objetos.Retangulo;
import fag.objetos.Musica;
import fag.objetos.Pessoa;
import fag.objetos.ContaLuz;
import fag.objetos.BicicletaAlugada;
import fag.objetos.ProdutoEstoque;
import fag.objetos.Temperatura;

public class Principal {

	public static void main(String[] args) {
		// atividadeUm();
		// atividadeDois();
		// atividadeTres();
		// atividadeQuatro();
		// atividadeCinco();
		// atividadeSeis();
		// atividadeSete();
		// atividadeOito();
		// atividadeNove();
		 atividadeDez();

	}

	public static void atividadeUm() {
		ContaBancaria conta = new ContaBancaria("Ana Clara", 1000.0);
		conta.depositar(500);
		conta.sacar(200);
		System.out.printf("\nSaldo final: R$ %.2f ", conta.getSaldo());
	}

	public static void atividadeDois() {
		Filme filme1 = new Filme("O Senhor dos Anéis", 4.9);
		Filme filme2 = new Filme("Amaldiçoada", 7);
		filme1.exibir();
		filme2.exibir();

	}

	public static void atividadeTres() {
		Funcionario c = new Funcionario("Carlos", 2000.00);
		System.out.printf("Antes:");
		c.exibir();
		c.aumentarSalario(10);
		System.out.printf("\n\nDepois do Aumento:");
		c.exibir();

	}

	public static void atividadeQuatro() {
		Retangulo a = new Retangulo(5.0, 3.0);
		a.exibir();
	}

	public static void atividadeCinco() {
		Musica m1 = new Musica("Musica 1", 125);
		Musica m2 = new Musica("Musica 2", 305);
		m1.exibir();
		m2.exibir();
	}

	public static void atividadeSeis() {
		Pessoa p = new Pessoa("Ana", 60.0, 1.55);
		p.exibir();
	}

	public static void atividadeSete() {
		  ContaLuz cl = new ContaLuz(100, 0.70); 
	        cl.exibir();

	}

	public static void atividadeOito() {
		 BicicletaAlugada ba = new BicicletaAlugada(4, 6.5); 
	        ba.exibir();
	}

	public static void atividadeNove() {
		 ProdutoEstoque prod = new ProdutoEstoque("Camiseta", 10);
	        prod.exibir();
	        prod.adicionarEstoque(5);
	        System.out.printf("\n\n Após adicionar:");
	        prod.exibir();
	        prod.removerEstoque(12); 
	        System.out.printf("\n\n Após remover:");
	        prod.exibir();
	}

	public static void atividadeDez() {
		Temperatura t = new Temperatura(25.0);
        t.exibir();
	}

}
