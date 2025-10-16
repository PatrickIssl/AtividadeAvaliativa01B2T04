package FernandoFolador;

public class Main {

	 public static void main(String[] args) {
		 
	        // 1. ContaBancaria:
	        ContaBancaria conta = new ContaBancaria("João", 500);
	        conta.depositar(200);
	        conta.sacar(100);
	        System.out.println("Saldo final: " + conta.getSaldo());

	        System.out.println();
	        
	        // 2. Filme:
	        Filme filme1 = new Filme("O Poderoso Chefão", 4.9);
	        Filme filme2 = new Filme();
	        filme2.setTitulo("A Origem");
	        filme2.setAvaliacao(4.7);
	        filme1.exibir();
	        filme2.exibir();
	        
	        System.out.println();

	        // 3. Funcionário:
	        Funcionario func = new Funcionario("Maria", 3000);
	        System.out.println("Salário antes: " + func.getSalario());
	        func.aumentarSalario(10);
	        System.out.println("Salário depois: " + func.getSalario());
	        
	        System.out.println();

	        // 4. Retângulo:
	        Retangulo ret = new Retangulo(4, 5);
	        System.out.println("Área: " + ret.area());
	        System.out.println("Perímetro: " + ret.perimetro());
	        
	        System.out.println();

	        // 5. Música:
	        Musica m1 = new Musica("Imagine", 183);
	        Musica m2 = new Musica("Hey Jude", 431);
	        System.out.println(m1.getTitulo() + " - " + m1.formatarDuracao());
	        System.out.println(m2.getTitulo() + " - " + m2.formatarDuracao());
	        
	        System.out.println();

	        // 6. Pessoa
	        Pessoa p = new Pessoa("Ana", 60, 1.65);
	        System.out.printf("IMC: %.2f\n", + p.calcularIMC());
	        System.out.println("Classificação: " + p.classificacaoIMC());
	        
	        System.out.println();

	        // 7. Conta de Luz:
	        ContaLuz contaLuz = new ContaLuz(150, 0.80);
	        System.out.println("Valor a pagar: " + contaLuz.calcularValorTotal());
	        
	        System.out.println();

	        // 8. Bicicleta Alugada:
	        BicicletaAlugada bike = new BicicletaAlugada(3, 15);
	        System.out.println("Valor do aluguel: " + bike.calcularValor());
	        
	        System.out.println();

	        // 9. Produto Estoque:
	        ProdutoEstoque prod = new ProdutoEstoque("Camiseta", 10);
	        prod.adicionarEstoque(5);
	        prod.removerEstoque(3);
	        System.out.println("Quantidade final: " + prod.getQuantidade());
	        
	        System.out.println();

	        // 10. Temperatura:
	        Temperatura temp = new Temperatura(25);
	        System.out.println("Fahrenheit: " + temp.paraFahrenheit());
	        System.out.println("Kelvin: " + temp.paraKelvin());
	    }
}
