package fag.objetos;

public class Main {
	public static void main(String[] args) {
		
		//filme
		Filme filme1 = new Filme("Godzilla II Rei dos Monstros", 5.0);
		Filme filme2 = new Filme("Kong Skull Island", 1.0);
		
		filme1.exibir();
		filme2.exibir();
	
		//conta bancária
	ContaBancaria conta = new ContaBancaria("Gisela", 1000.0);
	
	conta.Depositar(1000.0);
	conta.Sacar(800.0);
	
	System.out.println("\n\ntitular: "+ conta.getTitular());
	System.out.println("saldo atual: R$ "+ conta.getSaldo());
	
		//funcionario
	Funcionario funcionario = new Funcionario();
	funcionario.setNome("Gisela");
	funcionario.setSalario(2000.0);
	
	System.out.println("salario original: R$ "+ funcionario.getSalario());
	funcionario.aumentarSalario(25);
	System.out.println("salario atualuzado: R$ "+ funcionario.getSalario());
		
	
	//triangulo
}}
