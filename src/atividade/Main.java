package atividade;

public class Main {

	public static void main(String[] args) {
		ContaBancaria contaUm = new ContaBancaria("Leticia", 500);
		System.out.println("Saldo R$ " +contaUm.getSaldo());
		contaUm.depositar(1040);
		System.out.println("Saldo R$ " +contaUm.getSaldo());
		contaUm.sacar(300);
		System.out.println("Saldo R$ " +contaUm.getSaldo());
		System.out.printf("\n");
		
		Filme filmeUm = new Filme("Procurando Nemo", 5);
		Filme filmeDois = new Filme("Rapunzel", 5);
		System.out.println(filmeUm.exibir());
		System.out.println(filmeDois.exibir());
		System.out.printf("\n");
		
		Funcionario funcionario = new Funcionario();
		funcionario.setNome("Pitoco");
		funcionario.setSalario(3100.0);
		System.out.println("Salário antes aumento: " + funcionario.getSalario());
		funcionario.aumentarSalario(10.0);
		System.out.println("Salário depois  aumento: " + funcionario.getSalario());
		System.out.printf("\n");
		
		Retangulo retangulo = new Retangulo();
		retangulo.setLargura(5.0);
		retangulo.setAltura(8.0);
		System.out.println("Área: " + retangulo.area());
		System.out.println("Perímetro: " + retangulo.perimetro());
		System.out.printf("\n");
		
		Musica musica1 = new Musica();
		musica1.setTitulo("Opaió");
		musica1.setDuracaoSegundos(430);
		Musica musica2 = new Musica();
		musica2.setTitulo("Tel tel");
		musica2.setDuracaoSegundos(344);
		System.out.println("Música: " + musica1.getTitulo() + " - Duração: " + musica1.formatarDuracao());
		System.out.println("Música: " + musica2.getTitulo() + " - Duração: " + musica2.formatarDuracao());
		System.out.printf("\n");
		
		Pessoa pessoa = new Pessoa();
		pessoa.setNome("Leticia");
		pessoa.setPeso(60);
		pessoa.setAltura(1.60);
		System.out.printf("IMC: %.2f\n", pessoa.calcularIMC());
		System.out.println("Classificação: " + pessoa.classificacaoIMC());
		System.out.printf("\n");
		
		ContaLuz contaLuz = new ContaLuz();
		contaLuz.setConsumoKwh(190.0);
		contaLuz.setValorKwh(0.85);
		System.out.printf("Valor a pagar: R$ %.2f\n", contaLuz.calcularValorTotal());
		System.out.printf("\n");
		
		BicicletaAlugada aluguelBike = new BicicletaAlugada(3, 12.5);
		aluguelBike.exibirValorFinal();
		System.out.printf("\n");
		
		ProdutoEstoque produto = new ProdutoEstoque("Televisao", 10);
		produto.mostrarEstoque();
		produto.adicionarEstoque(41);
		produto.removerEstoque(3);
		produto.mostrarEstoque();
		System.out.printf("\n");
		
		Temperatura temp = new Temperatura(33);
        temp.mostrarTemperaturas();
	}

}
