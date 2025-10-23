package fag.objetos;

public class ContaBancaria {
	private String titular;
	private double saldo;
	
	public ContaBancaria(String titular, double saldo1) {
		setTitular(titular);
		if (saldo1>=0) {
			this.saldo=saldo1;
		}
	}
	
	public String getTitular() {
	return titular;
	}
	
	public void setTitular(String titular) {
		if(titular !=null && !titular.isBlank())
			this.titular=titular;
	}

	public double getSaldo() {
		return saldo;
	}
	
	public void Sacar(double sacar) {
		if (sacar<=saldo) {
			saldo-=sacar;
			return ;
		}else {
			System.out.println("saque inválido tente novamente!");
		}
	}
	
	public void Depositar(double depositar) {
		if(depositar>0) {
			saldo+=depositar;
		}
}
