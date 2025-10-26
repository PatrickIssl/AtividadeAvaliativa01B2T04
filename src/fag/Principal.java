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
	public static void main(String[] args) {
		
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
	
	public static void atividade1() {
		ContaBancaria conta = new ContaBancaria("Carlos", 100);
		System.out.println("----------Atividade 01-----------");
		conta.depositar(200);
		conta.sacar(25.5);
		conta.sacar(25.5);
		conta.sacar(30);
		System.out.println("Saldo final da conta: " + conta.getSaldo());
	}
	public static void atividade2() {
		Filme filme1 = new Filme("Senhor dos aneis");
		Filme filme2 = new Filme();
		System.out.println("\n----------Atividade 02-----------");
		filme2.setTitulo("Código limpo");
		
		filme1.setAvaliacao(4.5);
		filme2.setAvaliacao(5);
		
		filme1.exibir(filme1.getTitulo(),filme1.getAvaliacao());
		filme2.exibir(filme2.getTitulo(),filme2.getAvaliacao());
	}
	public static void atividade3() {
		Funcionario fun1 = new Funcionario();
		System.out.println("\n----------Atividade 03-----------");
		fun1.setNome("Felipe");
		fun1.setSalario(100);
		System.out.printf("Nome: %s | Salário: %.2f\n",fun1.getNome(),fun1.getSalario());
		
		fun1.aumentarSalario(50);
		
		System.out.printf("Salário com aumento\nNome: %s | Salário: %.2f\n",fun1.getNome(),fun1.getSalario());
		
	}
	public static void atividade4() {
		Retangulo retangulo = new Retangulo(2, 4.5);
		System.out.println("\n----------Atividade 04-----------");
		System.out.printf("Tamanho do retangulo: %.1f x %.1f\n", retangulo.getLargura(), retangulo.getAltura());
		System.out.printf("Área do retangulo: %.1f \n",retangulo.area());
		System.out.printf("Perímetro do retangulo: %.1f\n", retangulo.perimetro());
		
	}
	public static void atividade5() {
		
		Musica musica1 = new Musica();
		Musica musica2 = new Musica("Garota de Ipanema",243);//4:03
		System.out.println("\n----------Atividade 05-----------");
		musica1.setTitutlo("Life Could Be A Dream");
		musica1.setDuracaoSegundos(136);//2:16
		
		System.out.printf("Titulo: %s | Duração em segundos: %d \n",musica1.getTitulo(),musica1.getDuracaoSegundos());
		musica1.formatarDuracao();
		System.out.printf("Titulo: %s | Duração em segundos: %d \n",musica2.getTitulo(),musica2.getDuracaoSegundos());
		musica2.formatarDuracao();
		
	}
	public static void atividade6() {
		Pessoa pessoa = new Pessoa("Carlos", 65, 1.81);
		System.out.println("\n----------Atividade 06-----------");
		double imc = pessoa.retornaIMC();
		
		System.out.printf("Nome: %s| IMC: %.2f| Classificação: %s\n", pessoa.getNome(),imc, pessoa.classificacaoIMC(imc));
		
	}
	public static void atividade7() {
		ContaLuz conta = new ContaLuz(100, 1.25);
		System.out.println("\n----------Atividade 07-----------");
		System.out.printf("Consumo kwh: %.2f| Valor kwh: %.2f| total: R$ %.2f\n", conta.getConsumoKwh(),conta.getValorKwh(),conta.calcularValorTotal());
	}
	public static void atividade8() {
		BicicletaAlugada bicicleta = new BicicletaAlugada(2, 24.99);
		System.out.println("\n----------Atividade 08-----------");
		System.out.printf("Valor pago: %.2f\n", bicicleta.calcularValor());
		
	}
	public static void atividade9() {
		ProdutoEstoque produto = new ProdutoEstoque("Poco x6", 5);
		System.out.println("\n----------Atividade 09-----------");
		System.out.printf("produto: %s | Quantidade: %d\n",produto.getNome(),produto.getQuantidade());
		produto.adicionarEstoque(3);
		System.out.printf("produto: %s | Quantidade: %d\n",produto.getNome(),produto.getQuantidade());
		produto.removerEstoque(5);
		System.out.printf("produto: %s | Quantidade: %d\n",produto.getNome(),produto.getQuantidade());
	}
	public static void atividade10() {
		Temperatura temperatura = new Temperatura();
		System.out.println("\n----------Atividade 10-----------");
		temperatura.setCelsius(19);
		
		System.out.printf("Celsius:  %.2f \nFahrenheit: %.2f \nKelvin: %.2f\n", temperatura.getCelsius(), temperatura.paraFahrenheit(), temperatura.paraKelvin());
		
	}
}
