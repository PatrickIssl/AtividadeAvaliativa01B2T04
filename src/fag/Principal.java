package fag;

import Objetos.AluguelBicicleta;
import Objetos.ContaBancaria;
import Objetos.ContaLuz;
import Objetos.Funcionario;
import Objetos.Filme;
import Objetos.Musica;
import Objetos.Pessoa;
import Objetos.ProdutoEstoque;
import Objetos.Retangulo;
import Objetos.Temperatura;

public class Principal {
    public static void main(String[] args) {
    	
    	System.out.println("Conta bancaria");
        ContaBancaria contaBancaria = new ContaBancaria("Maria", 500);

        contaBancaria.depositar(200);
        contaBancaria.sacar(100);
        contaBancaria.sacar(200);

        System.out.println("Titular: " + contaBancaria.getTitular());
        System.out.println("Saldo final: R$ " + contaBancaria.getSaldo());
        
        System.out.println("\n Filme");
        Filme f1 = new Filme("O Rei Leão", 4.8);
        Filme f2 = new Filme("Batman", 3.9);

        f1.exibir();
        f2.exibir();
        
        System.out.println("\n Funcionario");
        Funcionario func = new Funcionario("João", 2000);
        System.out.println("Salário antes: R$ " + func.getSalario());
        func.aumentarSalario(10);
        System.out.println("Salário depois: R$ " + func.getSalario());

        System.out.println("\n Retangulo");
        Retangulo r = new Retangulo(5, 3);
        System.out.println("Área: " + r.area());
        System.out.println("Perímetro: " + r.perimetro());
        
        System.out.println("\n Musica");
        Musica m1 = new Musica("Imagine", 183);
        Musica m2 = new Musica("Let it be", 242);

        System.out.println(m1.getTitulo() + " - " + m1.formatarDuracao());
        System.out.println(m2.getTitulo() + " - " + m2.formatarDuracao());

        System.out.println("\nPessoa");
        Pessoa pessoa = new Pessoa("Ana", 60, 1.65);
        System.out.println("IMC: " + pessoa.calcularIMC());
        System.out.println("Classificação: " + pessoa.classificacaoIMC());

        System.out.println("\n Conta de Luz");
        ContaLuz contaLuz = new ContaLuz(250, 0.89);
        System.out.println("Valor total: R$ " + contaLuz.calcularValorTotal());

        System.out.println("\n Alguel de Bicicleta");
        AluguelBicicleta aluguel = new AluguelBicicleta(3, 12.5);
        System.out.println("Valor final: R$ " + aluguel.calcularValor());

        System.out.println("\n Estoque de Produto");
        ProdutoEstoque produto = new ProdutoEstoque("Caneta", 10);
        produto.adicionarEstoque(5);
        produto.removerEstoque(3);
        System.out.println("Quantidade final: " + produto.getQuantidade());
        
        System.out.println("\n Temperatura");
        Temperatura t = new Temperatura(25.0);

        System.out.println("Temperatura em Celsius: " + t.getCelsius());
        System.out.println("Em Fahrenheit: " + t.paraFahrenheit());
        System.out.println("Em Kelvin: " + t.paraKelvin());
    }
}
