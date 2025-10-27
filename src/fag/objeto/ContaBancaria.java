package fag.objeto;

public class ContaBancaria {
	
	private String titular;
	private Double saldo;
	
	public ContaBancaria(){}
		
		public ContaBancaria(String titular,Double saldo ) {
			setTitular(titular);
			setSaldo(saldo);

		}

		public String getTitular() {
			return titular;
		}

		public void setTitular(String titular) {
			if(titular == null) {
			System.out.println("O nome do titular não pode ser vazio");
			}
			this.titular = titular;
			
		}

		public Double getSaldo() {
			return saldo;
		}

		public void setSaldo(Double saldo) {
			if(saldo <=0) {
			System.out.println("saldo nao pode ser negativo");
			}	this.saldo = saldo;
		
		}
		
		public void depositar(Double valor) {
			if (valor <= 0) {
				System.out.println("valor invalido");
			}
			saldo += valor;
			System.out.println("valor depositado:" +valor);
		}
		public void sacar(double valor) {
	        if (valor <= 0) {
	            System.out.println("Valor de saque inválido. Deve ser positivo.");
	            return;
	        }
	        if (saldo - valor < 0) {
	            System.out.println("Saldo insuficiente para saque.");
	            return;
	        }
	        saldo -= valor;
	        System.out.println("Saque de R$" + valor);
	    }
	}

