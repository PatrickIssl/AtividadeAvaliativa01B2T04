package Fag;
import Obj.ContaBancaria;
import Obj.Filme;
import Obj.Funcionario;
import Obj.Retangulo;
import Obj.Musica;
import Obj.Pessoa;
import Obj.ContaLuz;
import Obj.BicicletaAlugada;
import Obj.ProdutoEstoque;
import Obj.Temperatura;

public class Principal {
    public static void main(String[] args) {
    	atv1();
    	atv2();
    	atv3();
    	atv4();
    	atv5();
    	atv6();
    	atv7();
    	atv8();
    	atv9();
    	atv10();
    }
    		public static void atv1() {
		        System.out.println("=== 1. Conta Bancária ===");
		        ContaBancaria conta = new ContaBancaria("Bruna", 1000);
		        conta.depositar(500);
		        conta.sacar(200);
		        System.out.println("Titular: " + conta.getTitular());
		        System.out.println("Saldo final: R$ " + conta.getSaldo());
    		}
    		public static void atv2() {
		        System.out.println("\n=== 2. Filme ===");
		        Filme f1 = new Filme("Interestelar", 5);
		        Filme f2 = new Filme("Divertida Mente 2", 4.5);
		        f1.exibir();
		        f2.exibir();
    		}
    		public static void atv3() {
		        System.out.println("\n=== 3. Funcionário ===");
		        Funcionario func = new Funcionario("Sulivan", 3000);
		        System.out.println("Funcionário: " + func.getNome());
		        System.out.println("Salário antes: R$ " + func.getSalario());
		        func.aumentarSalario(10);
		        System.out.println("Salário depois: R$ " + func.getSalario());
    		}
    
    		public static void atv4() {
		        System.out.println("\n=== 4. Retângulo ===");
		        Retangulo ret = new Retangulo(5, 3);
		        System.out.println("Largura :" + ret.getLargura());
		        System.out.println("Altura :" + ret.getAltura());
		        System.out.println("Área: " + ret.area());
		        System.out.println("Perímetro: " + ret.perimetro());
    		}
    		
    		public static void atv5() {
		        System.out.println("\n=== 5. Música ===");
		        Musica m1 = new Musica("Shape of You", 234);
		        Musica m2 = new Musica("Viva La Vida", 241);
		        System.out.println(m1.getTitulo() + " - " + m1.formatarDuracao());
		        System.out.println(m2.getTitulo() + " - " + m2.formatarDuracao());
    		}
    		public static void atv6() {
		        System.out.println("\n=== 6. Pessoa ===");
		        Pessoa p = new Pessoa("Ana", 65, 1.70);
		        System.out.println("Nome:" + p.getNome());
		        System.out.println("IMC: " + String.format("%.2f", p.calcularIMC()));
		        System.out.println("Classificação: " + p.classificacaoIMC());
    		}
    		public static void atv7() {
		        System.out.println("\n=== 7. Conta de Luz ===");
		        ContaLuz luz = new ContaLuz(150, 0.80);
		        System.out.println("Valor total da conta: R$ " + luz.calcularValorTotal());
    		}
    		public static void atv8() {
		        System.out.println("\n=== 8. Bicicleta Alugada ===");
		        BicicletaAlugada bike = new BicicletaAlugada(3, 15.0);
		        System.out.println("Horas:" + bike.getHoras());
		        System.out.println("Valor:" + bike.getValorHora());
		        System.out.println("Valor total do aluguel: R$ " + bike.calcularValor());
    		}
    		public static void atv9() {
		        System.out.println("\n=== 9. Produto em Estoque ===");
		        ProdutoEstoque prod = new ProdutoEstoque("Notebook", 10);
		        System.out.println("Produto:" + prod.getNome());
		        System.out.println("Quantidade:" + prod.getQuantidade());
		        prod.adicionarEstoque(5);
		        prod.removerEstoque(3);
		        System.out.println("Quantidade final em estoque: " + prod.getQuantidade());
    		}
    		public static void atv10() {
		        System.out.println("\n=== 10. Temperatura ===");
		        Temperatura t = new Temperatura(25);
		        System.out.println("Celsius: " + t.getCelsius());
		        System.out.println("Fahrenheit: " + t.paraFahrenheit());
		        System.out.println("Kelvin: " + t.paraKelvin());
		    }
		
}