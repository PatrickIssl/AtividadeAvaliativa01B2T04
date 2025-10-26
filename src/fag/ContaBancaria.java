package fag;

public class ContaBancaria {
	
	private String titular;
	private double saldo;
	
	
	public ContaBancaria(String string, double d) {
		// TODO Auto-generated constructor stub
	}
	public String getTitular() {
		return titular;
	}
	public void setTitular(String titular) {
		 if (titular != null && !titular.isBlank()) {
	            this.titular = titular;
	        } else {
	            System.out.println("Erro: o nome do titular não pode ser vazio!");
	            this.titular = "Sem nome";
			  
		  }
   
	}
	public double getSaldo() {
		return saldo;
	}
	public void setSaldo(double saldo) {
		  if (saldo < 0) {
	            System.out.println("Erro.");
	            this.saldo = 0;
	        } else {
	            this.saldo = saldo;
	        }
	   
	}
	 public void depositar(double valor) {
	        if (valor > 0) {
	            saldo += valor;
	            System.out.println("Depósito de R$" + valor + " realizado com sucesso!");
	        } else {
	            System.out.println("Erro.");
	        }
	    }
	 public void sacar(double valor) {
	        if (valor <= 0) {
	            System.out.println("Erro: valor incorreto");
	        } else if (valor > saldo) {
	            System.out.println("Erro: saldo insuficiente!");
	        } else {
	            saldo -= valor;
	            System.out.println("Saque de R$" + valor + " realizado com sucesso!");
	        }
	    }
	 
	
	
	

}
