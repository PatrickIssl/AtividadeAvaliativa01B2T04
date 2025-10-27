package validar;
import atividade.*;

public class exercicios {
	
	public static void main(String[] args) {
		//exercicio1();
		exercicio2();
		//exercicio3();
		//exercicio4();
		//exercicio5();
		//exercicio6();
		//exercicio7();
		//exercicio8();
		//exercicio9();
		//exercicio10();	
		
	}
	
	public static void exercicio1() {
		ContaBancaria contabancaria = new ContaBancaria("Paulinho", 1000);
		contabancaria.deposito(300.0);
		contabancaria.saque(150.0);
		contabancaria.termino();
	}
	
	public static void exercicio2() {
		Filme filme1 = new Filme("O palhaço verde sem chapeu", 2.5);
		Filme filme2 = new Filme();
		filme2.setTitulo("Os pernoitados");
		filme2.setAvaliacao(3.0);
		
		filme1.mostrar();
		filme2.mostrar();
	}
	public static void exercicio3() {
		Funcionario funcionario = new Funcionario("Arnold", 3500);
		System.out.println("Salario antes de aumentar o salario:");
		funcionario.exibir();
		funcionario.aumentarsalario(500);
		System.out.println("Salario depois de aumentar o salario:");
		funcionario.exibir();
	}
	public static void exercicio4() {
		Retangulo retangulo = new Retangulo(10,8);
		System.out.printf("Largura: %.2f", retangulo.getLargura());
		System.out.printf("Altura: %.2f", retangulo.getAltura());
		System.out.printf("Área: %.2f%n", retangulo.getArea());
	    System.out.printf("Perímetro: %.2f%n", retangulo.getPerimetro());
	}
	public static void exercicio5() {
		Musica musica1 = new Musica("Planos", 209);
		Musica musica2 = new Musica("Sanguessuga", 232);
		System.out.println(musica1.Titulo() + "     " + musica1.formatarDuracao());
		System.out.println(musica2.Titulo() + "     " + musica2.formatarDuracao());
		 
	}
	public static void exercicio6() {
		IMC IMC = new IMC("Anderson", 74.6, 1.77);
		System.out.println("Informações: ");
		System.out.printf("Nome: ", IMC.getNome());
        System.out.printf("Peso: %.2f kg", IMC.getPeso());
        System.out.printf("Altura: %.2f m", IMC.getAltura());
        double x = IMC.CalcularIMC();
        System.out.printf("IMC: %.2f", x);
        System.out.println("Classificação do IMC: " + IMC.classificacao());
						
	}
	public static void exercicio7() {
		Luz luz = new Luz(234,1.20);
		System.out.println("Informações sobre a conta:");
		System.out.printf("Consumo: %.2f Kwh", luz.getConsumo());
		System.out.printf("Preço a ser cobrado por Kwh: %.2f", luz.getValor());
		System.out.printf("Preço total a ser pago: %.2f", luz.calcularValorTotal());
	}
	
	public static void exercicio8() {
		Aluguel aluguel = new Aluguel(2,22.75);
		System.out.printf("Horas alugadas: %d", aluguel.getHoras());
		System.out.printf("Valor por hora:  %.2f", aluguel.getValorh());
		System.out.printf("Valor total: %.2f", aluguel.calcularvalor());
	}
	
	public static void exercicio9() {
		produto produto = new produto("Estojo escolar", 25);
		System.out.println("Nome do produto: " + produto.getNome());
		System.out.println("Quantidade do produto: " +  produto.getQuantidade());
		produto.adicionarEstoque(1);
		System.out.println("Quantidade de produtos após o aumento: " + produto.getQuantidade());
		produto.removerEstoque(1);
		System.out.println("Quantidade de produtos após a diminuição: " + produto.getQuantidade());
		System.out.println("Quantidade de produtos final: " + produto.getQuantidade());
	}
	
	public static void exercicio10() {
		Temperatura temperatura =  new Temperatura(33);
		System.out.printf("Temperatura em Celsius:  %.2f", temperatura.paraCelsius());
		System.out.printf("Temperatura em Fahrenheit:  %.2f", temperatura.paraFahrenheit());
		System.out.printf("Temperatura em Kelvin:  %.2f", temperatura.paraKelvin());
	}
}
