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
		// testarContaBancaria();
		// testarConstrutoresFilme();
		// testarAumentoSalario();
		// testarRetangulo();
		 testarMusicas();
		// testarCalculoIMC();
		// testarContaLuz();
		// testarAluguelBicicleta();
		// testarControleEstoque();
		// testarConversaoTemperatura();

	}

	public static void testarContaBancaria() {
		System.out.println("=== TESTE CONTA BANCÁRIA ===");
		ContaBancaria conta = new ContaBancaria("Bruno Marçal", 1000);
		conta.depositar(500);
		conta.sacar(200);
		conta.sacar(1500);
		conta.depositar(-50);
		System.out.println("Saldo final: R$" + conta.getSaldo());
	}

	public static void testarConstrutoresFilme() {
		System.out.println("=== TESTANDO CONSTRUTORES DE FILME ===");

		Filme filme1 = new Filme();
		filme1.setTitulo("O Senhor dos Pasteis");
		filme1.setAvaliacao(4.8);

		Filme filme2 = new Filme("XENA", 5.0);

		filme1.exibir();
		filme2.exibir();
	}

	public static void testarAumentoSalario() {
		System.out.println("=== TESTANDO AUMENTO DE SALÁRIO ===");

		Funcionario funcionario = new Funcionario("Bruno Marçal", 3000);

		System.out.println("Salário atual de " + funcionario.getNome() + ": R$" + funcionario.getSalario());

		funcionario.aumentarSalario(10);

		System.out.println("Novo salário de " + funcionario.getNome() + ": R$" + funcionario.getSalario());
	}

	public static void testarRetangulo() {
		System.out.println("=== TESTANDO CÁLCULOS DO RETÂNGULO ===");

		Retangulo ret = new Retangulo(5.0, 3.0);

		System.out.println("Largura: " + ret.getLargura());
		System.out.println("Altura: " + ret.getAltura());
		System.out.println("Área: " + ret.area());
		System.out.println("Perímetro: " + ret.perimetro());
	}

	public static void testarMusicas() {
		System.out.println("=== TESTANDO MÚSICAS E FORMATAÇÃO DE DURAÇÃO ===");

		Musica musica1 = new Musica("Bohemian Rhapsody", 354);
		Musica musica2 = new Musica("Imagine", 183);

		System.out.println("Música: " + musica1.getTitulo() + " | Duração: " + musica1.formatarDuracao());
		System.out.println("Música: " + musica2.getTitulo() + " | Duração: " + musica2.formatarDuracao());
	}

	public static void testarCalculoIMC() {
		System.out.println("=== TESTANDO CÁLCULO DE IMC ===");

		Pessoa pessoa = new Pessoa("Bruno Marçal", 75.0, 1.78);

		double imc = pessoa.calcularIMC();

		System.out.printf("Nome: %s%n", pessoa.getNome());
		System.out.printf("IMC: %.2f%n", imc);
		System.out.println("Classificação: " + pessoa.classificacaoIMC());
	}

	public static void testarContaLuz() {
		System.out.println("=== TESTANDO CONTA DE LUZ ===");

		ContaLuz conta = new ContaLuz(250.5, 0.89);

		double total = conta.calcularValorTotal();

		System.out.printf("Consumo: %.2f kWh%n", conta.getConsumoKwh());
		System.out.printf("Valor por kWh: R$%.2f%n", conta.getValorKwh());
		System.out.printf("Valor total a pagar: R$%.2f%n", total);
	}

	public static void testarAluguelBicicleta() {
		System.out.println("=== TESTANDO ALUGUEL DE BICICLETA ===");

		BicicletaAlugada aluguel = new BicicletaAlugada(3, 12.50);

		double total = aluguel.calcularValor();

		System.out.printf("Horas alugadas: %d%n", aluguel.getHoras());
		System.out.printf("Valor por hora: R$%.2f%n", aluguel.getValorHora());
		System.out.printf("Valor total a pagar: R$%.2f%n", total);
	}

	public static void testarControleEstoque() {
		System.out.println("=== TESTANDO CONTROLE DE ESTOQUE ===");

		ProdutoEstoque produto = new ProdutoEstoque("Teclado Gamer", 10);

		System.out.println("Produto: " + produto.getNome());
		System.out.println("Estoque inicial: " + produto.getQuantidade());

		produto.adicionarEstoque(5);
		produto.removerEstoque(3);

		System.out.println("Estoque final: " + produto.getQuantidade());
	}
	  public static void testarConversaoTemperatura() {
	        System.out.println("=== TESTANDO CONVERSÃO DE TEMPERATURA ===");
	       
	        Temperatura temp = new Temperatura(25.0);

	        System.out.println("Temperatura em Celsius: " + temp.getCelsius() + "°C");
	        System.out.println("Em Fahrenheit: " + temp.paraFahrenheit() + "°F");
	        System.out.println("Em Kelvin: " + temp.paraKelvin() + " K");
	    }
}