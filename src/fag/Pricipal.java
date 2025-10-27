package fag;

import fag.objeto.ContaBancaria;
import fag.objeto.Filme;
import fag.objeto.Funcionario;
import fag.objeto.Retangulo;
import fag.objeto.Pessoa;
import fag.objeto.ContaLuz;
import fag.objeto.Bicicleta;
import fag.objeto.Musica;
import fag.objeto.Produto;
import fag.objeto.Temperatura;






public class Pricipal {

	public static void main(String[] args) {
	   //conta bancaria
		ContaBancaria conta = new ContaBancaria("Arthur", 500.0);

	        conta.depositar((double) 222);
	        conta.sacar(100);
	        conta.sacar(700); 

	        System.out.println("\nTitular: " + conta.getTitular());
	        System.out.println("Saldo final: R$" + conta.getSaldo());
	        //filme
	        Filme filme1 = new Filme("Interestelar", 4.8);
	        Filme filme2 = new Filme();
	        filme2.setTitulo("Homem-Aranha: Sem Volta para Casa");
	        filme2.setAvaliacao(4.5);
	        filme1.exibir();
	        filme2.exibir();
	        //funcionario
	        Funcionario funcionario = new Funcionario("Arthur", 3000.0);

	        System.out.println("Funcionário: " + funcionario.getNome());
	        System.out.println("Salário antes: R$" + funcionario.getSalario());

	        funcionario.aumentarSalario(10);

	        System.out.println("Salário depois: R$" + funcionario.getSalario());
	        
	        //retangulo
	        Retangulo ret = new Retangulo(5.0, 3.0);

	        System.out.println("Retângulo:");
	        System.out.println("Largura: " + ret.getLargura());
	        System.out.println("Altura: " + ret.getAltura());
	        System.out.println("Área: " + ret.area());
	        System.out.println("Perímetro: " + ret.perimetro());
	 
//	  pessoa
	        Pessoa p1 = new Pessoa("Arthur", 70, 1.75);

	        System.out.printf("Nome: %s%n", p1.getNome());
	        System.out.printf("IMC: %.2f%n", p1.calcularIMC());
	        System.out.println("Classificação: " + p1.classificacaoIMC());
	        
//	        conta
	        ContaLuz conta1 = new ContaLuz(150, 0.75);
	        System.out.println("Valor da conta de luz: R$ " + conta1.calcularValorTotal());

	        //  Bicicleta Alugada
	        Bicicleta aluguel = new Bicicleta(3, 15.0);
	        System.out.println("Valor do aluguel da bicicleta: R$ " + aluguel.calcularValor());
	
//	        musica
	        Musica m1 = new Musica("Shape of You", 245);
	        Musica m2 = new Musica("Bohemian Rhapsody", 354);

	        System.out.println(m1.getTitulo() + " - " + m1.formatarDuracao());
	        System.out.println(m2.getTitulo() + " - " + m2.formatarDuracao());
	        
	        

	        
	}
	
}
	


