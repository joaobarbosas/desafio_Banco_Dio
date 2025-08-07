package application;

public class ContaCorrente extends Conta{

	private double limiteChequeEspecial;

	public ContaCorrente(Cliente cliente, double limiteChequeEspecial) {
		super(cliente);
		this.limiteChequeEspecial = limiteChequeEspecial;
	}


	public double getLimiteChequeEspecial() {
		return limiteChequeEspecial;
	}


	@Override
	public void imprimirExtrato() {
		System.out.println("=== Extrato Conta Corrente ===");
		super.imprimirInfosComuns();
	}
	
	@Override
	public boolean sacar(double valor) {
	    if (valor > (this.saldo + this.limiteChequeEspecial)) {
	        System.out.println("Saque não realizado. Valor excede saldo e limite do cheque especial.");
	        return false;
	    } else {
	        this.saldo -= valor;
	        return true;
	    }
	}
}
