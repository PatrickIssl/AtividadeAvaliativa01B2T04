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

public class Main {

	public static void main(String[] args) {

		atividadeUm();
		atividadeDois();
		atividadeTres();
		atividadeQuatro();
		atividadeCinco();
		atividadeSeis();
		atividadeSete();
		atividadeOito();
		atividadeNove();
		atividadeDez();

	}

	public static void atividadeUm()
	{

		var conta = new ContaBancaria("Buratto");
		conta.depositar(300);
		
		System.out.println(conta.consultarSaldo());
		System.out.println(conta.consultarTitular());
		
		conta.sacar(300);
		conta.sacar(100);

		conta.depositar(1000);
		
		conta.extrato();
	}
	
	public static void atividadeDois()
	{

		var filme1 = new Filme("O Hobbit", 4.8);
		var filme2 = new Filme("Senhor dos Anéis", 5.0);
		
		filme1.exibir();
		filme2.exibir();
	}
	
	public static void atividadeTres()
	{
		
		var func1 = new Funcionario("Buratto", 2800.84);
		System.out.println("Funcionário: " + func1.getNome());
		System.out.println("Salário antes do acréscimo: R$" + func1.getSalario());
		
		func1.aumentarSalario(10.0);
		
		System.out.println("Salário após o acréscimo: R$" + func1.getSalario());
	}
	
	public static void atividadeQuatro() {

		var retangulo = new Retangulo(2, 5);
		var areaRetangulo = retangulo.getArea();
		var perimetroRetangulo = retangulo.getPerimetro();
	
		System.out.println("Dimensões: " + retangulo.getAltura() + "cm x " + retangulo.getLargura() + "cm");
		System.out.println("Área: " + areaRetangulo);
		System.out.println("Perímetro: " + perimetroRetangulo);
	}
	
	public static void atividadeCinco() {

		var m1 = new Musica("Aleatóra", 300);
		var m2 = new Musica("Aleatóra", 315);
		
		System.out.println("Musica: " + m1.getTitulo() + " - Duração: " + m1.formatarDuracao() + "m");
		System.out.println("Musica: " + m2.getTitulo() + " - Duração: " + m2.formatarDuracao() + "m");
	}
	
	public static void atividadeSeis()
	{

		var p1 = new Pessoa("Buratto", 62.0, 1.70);
		
		var imc = p1.calcularIMC();
		var classificaoIMC = p1.classificacaoIMC();
		
		System.out.println("IMC: " + imc);
		System.out.println(classificaoIMC);
		
	}
	
	public static void atividadeSete()
	{

		var contaLuz = new ContaLuz(150, 3.5);
		System.out.println("Valor da conta: R$" + contaLuz.calcularValorTotal());
	}
	
	public static void atividadeOito()
	{

		var bicicletaAlugada = new BicicletaAlugada(21, 5.60);
		System.out.println("Quantidade de horas alugadas: " + bicicletaAlugada.getHoras());
		System.out.println("Valor da hora: R$" + bicicletaAlugada.getValorHora());
		System.out.println("Valor à pagar: R$" + bicicletaAlugada.calcularValor());
	}
	
	public static void atividadeNove()
	{

		var p1 = new ProdutoEstoque("", 35);
		
		p1.removerEstoque(55);
		
		p1.adicionarEstoque(150);
		
		System.out.println("Quantidade final em estoque: " + p1.getQuantidade());
		
	}
	
	public static void atividadeDez()
	{

		var temp = new Temperatura(30);
		System.out.println("Temperatura inicial: " + temp.getTemperatura() + "C");
		var tempFahrenheit = temp.paraFahrenheit();
		System.out.println("Convertido para Fahrenheit: " + tempFahrenheit + "F");
		var tempKelvin = temp.paraKelvin();
		System.out.println("Convertido para Kelvin: " + tempKelvin + "K");
	}
}