package fag;

import fag.objetos.*; 

public class Principal {

	public static void main(String[] args) {
		
		// exercicioUm();
		// exercicioDois();
		// exercicioTres();
		//exercicioQuatro();
		// exercicioCinco();
		// exercicioSeis();
		// exercicioSete();
		// exercicioOito();
		//exercicioNove();
		exercicioDez();
		
	}

	public static void exercicioUm() {
		ContaBancaria contabancaria = new ContaBancaria("Juninho Portugal", 2000);
		
		contabancaria.depositar(500.00);
		contabancaria.sacar(200.00);
		
		contabancaria.mostrarInformacoes();
	}
	
	public static void exercicioDois() {
		Filme filme1 = new Filme("A morte do coelho do guarda chuva", 4.9);
		Filme filme2 = new Filme();
		filme2.setTitulo("Casa da cachaça");
		filme2.setAvaliacao(3.0);
		
		filme1.exibir();
		filme2.exibir();
		
	}
	
	public static void exercicioTres() {
		Funcionario funcionario = new Funcionario("Juninho Portugal", 2000.00);
		
		System.out.println("Antes do aumento:");
		funcionario.exibir();
		
		funcionario.aumentarSalario(10);
		
		System.out.println("Depois do aumento:");
		funcionario.exibir();
		
	}
	
	public static void exercicioQuatro() {
		Retangulo retangulo = new Retangulo(5.0, 3.0);
		
	    System.out.printf("Largura: %.2f%n", retangulo.getLargura());
	    System.out.printf("Altura: %.2f%n", retangulo.getAltura());
	    System.out.printf("Área: %.2f%n", retangulo.area());
	    System.out.printf("Perímetro: %.2f%n", retangulo.perimetro());
		
	}
	
	public static void exercicioCinco() {
		Musica musica1 = new Musica("Bohemian Rhapsody", 354);
        Musica musica2 = new Musica("Garota de Ipanema", 276);

        System.out.println("🎵 Lista de músicas:");
        System.out.println(musica1.getTitulo() + " - " + musica1.formatarDuracao());
        System.out.println(musica2.getTitulo() + " - " + musica2.formatarDuracao());
	}
	
	public static void exercicioSeis() {
		Pessoa pessoa = new Pessoa("Juninho Portugal", 68.8, 1.90);
		
		System.out.println("Dados da pessoa: ");
		System.out.printf("Nome: ", pessoa.getNome());
        System.out.printf("Peso: %.1f kg%n", pessoa.getPeso());
        System.out.printf("Altura: %.2f m%n", pessoa.getAltura());
        
        double imc = pessoa.calcularIMC();
        System.out.printf("IMC: %.2f%n", imc);
        System.out.println("Classificação: " + pessoa.classificarIMC());
        
	} 
	
	public static void exercicioSete() {
		ContaLuz conta = new ContaLuz(300, 1.24);
		
		System.out.println("Conta de luz: ");
		System.out.printf("Consumo: %.2f Kwh%n", conta.getConsumoKwh());
        System.out.printf("Valor por kWh: R$ %.2f%n", conta.getValorKwh());
        System.out.printf("Valor total a pagar: R$ %.2f%n", conta.calcularValorTotal());
        
	}
	
	public static void exercicioOito() {
        BicicletaAlugada aluguel = new BicicletaAlugada(3, 12.50);

        System.out.println("🚴‍♂️ Aluguel de Bicicleta");
        System.out.printf("Horas alugadas: %d%n", aluguel.getHoras());
        System.out.printf("Valor por hora: R$ %.2f%n", aluguel.getValorHora());
        System.out.printf("Valor total a pagar: R$ %.2f%n", aluguel.calcularValor());
        
	}
	
	public static void exercicioNove() {
		ProdutoEstoque produto = new ProdutoEstoque("Pano de prato", 10);
		System.out.println("Controle de estoque: ");
        System.out.println("Produto: " + produto.getNome());
        System.out.println("Quantidade inicial: " + produto.getQuantidade());

        produto.adicionarEstoque(5);
        System.out.println("Após adicionar 5 unidades: " + produto.getQuantidade());

        produto.removerEstoque(3);
        System.out.println("Após remover 3 unidades: " + produto.getQuantidade());
        
        System.out.println("Quantidade final em estoque: " + produto.getQuantidade());
        
	}
	
	public static void exercicioDez() {
		Temperatura temperatura =  new Temperatura(25.0);
		
		System.out.println("Conversoes de temperatura: ");
        System.out.printf("Celsius: %.2f°C%n", temperatura.getCelsius());
        System.out.printf("Fahrenheit: %.2f°F%n", temperatura.paraFahrenheit());
        System.out.printf("Kelvin: %.2f K%n", temperatura.paraKelvin());
	}
	
}
