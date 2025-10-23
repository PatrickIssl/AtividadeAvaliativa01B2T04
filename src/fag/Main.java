package fag;

import fag.objetos.BicicletaAlugada;
import fag.objetos.ContaBancaria;
import fag.objetos.ContaLuz;
import fag.objetos.Filme;
import fag.objetos.Funcionario;
import fag.objetos.Musica;
import fag.objetos.Pessoa;
import fag.objetos.ProdutoEstoque;
import fag.objetos.Retangulo;
import fag.objetos.Temperatura;

public class Main {
	public static void main(String[] args) {
		ContaBancaria contaB = new ContaBancaria("Ni", 1000);
		contaB.depositar(200);
		contaB.mostrarSaldo();
		contaB.sacar(100);
		contaB.mostrarSaldo();
		Filme primFilme = new Filme("A culpa é das estrelas", 5.0);
		primFilme.exibir();
		Filme segunFilme = new Filme("Cinderela", 4.5);
		segunFilme.exibir();
		Funcionario funcionario = new Funcionario("Ni", 1000);
		funcionario.mostrarSalario();
		funcionario.aumentarSalario(10);
		funcionario.mostrarSalario();
		Retangulo retangulo = new Retangulo(10, 10);
		System.out.printf("Perimetro: %f\n", retangulo.perimetro());
		System.out.printf("Area: %f\n", retangulo.area());
		Musica primMusica = new Musica("Deus é maior", 360);
		System.out.printf("Música: %s | Duração: %s\n", primMusica.getTitulo(), primMusica.formatarDuracao());
		Musica segunMusica = new Musica("Olha a onda!", 300);
		System.out.printf("Música: %s | Duração: %s\n", segunMusica.getTitulo(), segunMusica.formatarDuracao());
		Pessoa pessoa = new Pessoa("Ni", 75, 1.80);
		System.out.printf("Classificação: %s\n", pessoa.classificacaoIMC());
		System.out.printf("IMC: %.2f\n", pessoa.calcularIMC());
		ContaLuz contaDeLuz = new ContaLuz(250, 0.85);
		System.out.printf("total da conta de luz: %.2f reais\n", contaDeLuz.calcularValorTotal());
		BicicletaAlugada aluguelBike = new BicicletaAlugada(3, 12.5);
		aluguelBike.exibirValorFinal();
		ProdutoEstoque produto = new ProdutoEstoque("Notebook", 10);
		produto.mostrarEstoque();
		produto.adicionarEstoque(5);
		produto.removerEstoque(3);
		produto.mostrarEstoque();
		Temperatura temp = new Temperatura(25);
        temp.mostrarTemperaturas();
	}
}
