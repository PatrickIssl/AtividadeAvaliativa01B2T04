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

public class Principal {
	public static void main (String[] args) {
		atividade1();
		atividade2();
		atividade3();
		atividade4();
		atividade5();
		atividade6();
		atividade7();
		atividade8();
		atividade9();
		atividade10();
	}

	public static void atividade1 () {
		ContaBancaria contabancaria = new ContaBancaria("Matheus", 1000);
		
		contabancaria.Depositar(2000);
		contabancaria.Sacar(500);
		
		System.out.println("O titular " + contabancaria.GetTitular() + " tem " + contabancaria.GetSaldo() + " de saldo");
	}
	
	public static void atividade2 () {
		Filme filme = new Filme("Demon Slayer: Castelo infinito", 5);
		Filme filme2 = new Filme("Chainsaw Man", 5);
		filme.Exibir();
		filme2.Exibir();
	}
	
	public static void atividade3 () {
		Funcionario func = new Funcionario("Matheus", 2000);
		System.out.println("salario do funcionario " + func.GetNome() + " antes aumento " + func.GetSalario());
		func.aumentarsalario(10);
		System.out.println("salario do funcionario " + func.GetNome() + " depois aumento " + func.GetSalario());
	}
	
	public static void atividade4 () {
		Retangulo retng = new Retangulo(10, 15);
		System.out.println("A area do triangulo é " + retng.area() + " e o perimetro é " + retng.perimetro());
	}
	
	public static void atividade5 () {
		Musica musica1 = new Musica("Animal I Have Become", 191);
		Musica musica2 = new Musica("Monster", 182);
		System.out.println(musica1.getTitulo() + " | " + musica1.formatarDuracao());
		System.out.println(musica2.getTitulo() + " | " + musica2.formatarDuracao());
	}
	
	public static void atividade6 () {
		Pessoa pessoa = new Pessoa("Matheus", 70, 1.70);
		System.out.println(pessoa.getNome() + " seu imc é " + pessoa.calcularIMC() + " e você está " + pessoa.classificacaoIMC());
	}
	
	public static void atividade7 () {
		ContaLuz ct = new ContaLuz(1.2, 3.3);
		System.out.println("O valor a pagar é " + ct.calcularValorTotal());
	}
	
	public static void atividade8 () {
		BicicletaAlugada ba = new BicicletaAlugada(3, 5);
		System.out.println("O clinte alugou a bicicleta por " + ba.getHoras() + " horas, com o valor de " + ba.getValorhora() + ", o que da um total de " + ba.calcularValor());
	}
	
	public static void atividade9 () {
		ProdutoEstoque pe = new ProdutoEstoque("notebook", 500);
		pe.adicionarEstoque(1000);
		pe.removerEstoque(500);
		System.out.println("O produto " + pe.getNome() + " tem " + pe.getQuantidade() + " em estoque");
	}
	
	public static void atividade10 () {
		Temperatura temp = new Temperatura(30);
		System.out.println("A temperatura de " + temp.getCelsius() + ". Em Fahrenheit: " + temp.paraFahrenheit() + "; em Kelvin: " + temp.paraKelvin());
	}
}
