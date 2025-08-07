package application;

public abstract class Conta implements Iconta {

	private static final int AGENCIA_PADRAO = 1;
	private static int SEQUENCIAL = 1;

	protected int agencia;
	protected int numero;
	protected double saldo;
	protected Cliente cliente;

	public Conta(Cliente cliente) {
		this.agencia = Conta.AGENCIA_PADRAO;
		this.numero = SEQUENCIAL++;
		this.cliente = cliente;
	}
	
	public Cliente getCliente() {
	    return this.cliente;
	}

	@Override
	public boolean sacar(double valor) {
	    if (valor > this.saldo) {
	        System.out.println("Saque não realizado. Saldo insuficiente.");
	        return false; // 
	    } else {
	        this.saldo -= valor;
	        return true; 
	    }
	}
	
	@Override
	public void depositar(double valor) {
		saldo += valor;
	}

	@Override
	public void transferir(double valor, Iconta contaDestino) {
		if (contaDestino == null) {
			throw new IllegalArgumentException("A conta de destino não pode ser nula!");
		}
		boolean saqueFoiRealizado = this.sacar(valor);
		if (saqueFoiRealizado) {
			contaDestino.depositar(valor);
			System.out.println("Transferência de R$ " + valor + " realizada com sucesso.");
		} else {
			System.out.println("Operação de transferência não concluída.");
		}
	}

	public int getAgencia() {
		return agencia;
	}

	public int getNumero() {
		return numero;
	}

	public double getSaldo() {
		return saldo;
	}

	protected void imprimirInfosComuns() {
		System.out.println(String.format("Titular: %s", this.cliente.getNome()));
		System.out.println(String.format("Agencia: %d", this.agencia));
		System.out.println(String.format("Numero: %d", this.numero));
		System.out.println(String.format("Saldo: %.2f", this.saldo));
	}

}
