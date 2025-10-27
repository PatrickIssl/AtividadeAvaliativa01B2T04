package principal;

import AtividadeUm.ContaBancaria;
import AtividadeDois.*;
import AtividadeTres.*;
import AtividadeQuatro.*;
import AtividadeCinco.*;
import AtividadeSeis.*;
import AtividadeSete.*;
import AtividadeOito.*;
import AtividadeNove.*;
import AtividadeDez.*;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("Escolha o exercício que deseja executar (1 a 10):");
		int escolha = scanner.nextInt();

		switch (escolha) {
		case 1:
			atividadeUm();
			break;
		case 2:
			atividadeDois();
			break;
		case 3:
			atividadeTres();
			break;
		case 4:
			atividadeQuatro();
			break;
		case 5:
			atividadeCinco();
			break;
		case 6:
			atividadeSeis();
			break;
		case 7:
			atividadeSete();
			break;
		case 8:
			atividadeOito();
			break;
		case 9:
			atividadeNove();
			break;
		case 10:
			atividadeDez();
			break;
		default:
			System.out.println("Opção inválida. Por favor, escolha um número de 1 a 10.");
			break;
		}

		scanner.close();
	}

	public static void atividadeUm() {
		var conta = new ContaBancaria("Ronaldo", 100);
		conta.botaGrana(100);
		conta.tiraGrana(50);
		
		System.out.println(conta.pegaGrana());
		System.out.println(conta.pegaTitular());
	}

	public static void atividadeDois() {
		Filme filme1 = new Filme("O poderoso chefão", 3.5);
		Filme filme2 = new Filme("Taxi Driver", 5.0);
		
		System.out.println(filme1.pegaNome());
		System.out.println(filme1.pegaNota());
	}

	public static void atividadeTres() {
		var func1 = new Funcionario("Mendes", 2935.54);
		func1.darAumento(10.0);

		System.out.println("Salário após o acréscimo: R$" + func1.pegaSalario());
	}

	public static void atividadeQuatro() {
		Retangulo retangulo = new Retangulo(2, 5);

		System.out.println("Dimensões: " + retangulo.pegaLargura() + "cm" + retangulo.pegaAltura() + "cm");
		System.out.println("Área: " + retangulo.calculaArea());
	}

	public static void atividadeCinco() {
		Musica melhorMusica = new Musica("Ela desce", 378);

		System.out.println(
				"Musica: " + melhorMusica.pegaNome() + " - Duração: " + melhorMusica.converterParaMinutos() + "m");
	}

	public static void atividadeSeis() {
		Pessoa pessoa1 = new Pessoa("Gabriel", 78.0, 1.72);

		double imc = pessoa1.calculaIMC();
		String imcClassificado = pessoa1.veComoTa();

		System.out.println("IMC: " + imc);
		System.out.println(imcClassificado);

	}

	public static void atividadeSete() {
		ContaLuz contaLuz = new ContaLuz(355, 6.6);
		System.out.println("Valor da conta para pagar: R$" + contaLuz.calcularTotal());
	}

	public static void atividadeOito() {
		Bicicleta bicicletaAlugada = new Bicicleta(193, 2.53);
		System.out.println("horas alugadas: " + bicicletaAlugada.pegaHoras());
		System.out.println("preço da hora: R$" + bicicletaAlugada.pegaPrecoHora());
		System.out.println("valor para pagar: R$" + bicicletaAlugada.calculaTotal());
	}

	public static void atividadeNove() {
		Estoque meuProduto = new Estoque("Mingau de arroz", 22);

		meuProduto.RemoveEstoque(10);

		meuProduto.colocaMais(100);

		System.out.println("Quantidade final em estoque: " + meuProduto.verQuantidade());

	}

	public static void atividadeDez() {

		Temperatura temp = new Temperatura(30);
		System.out.println("Temperatura inicial: " + temp.pegaTemperatura() + "C");
		var tempFahrenheit = temp.convertePraFahrenheit();
		System.out.println("Convertido para Fahrenheit: " + tempFahrenheit + "F");
		var tempKelvin = temp.convertePraKelvin();
		System.out.println("Convertido para Kelvin: " + tempKelvin + "K");
	}
}
