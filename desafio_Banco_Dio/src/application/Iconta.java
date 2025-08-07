package application;

public interface Iconta {

    boolean sacar(double valor);
	
	void depositar(double valor);
	
	void transferir(double valor, Iconta contaDestino);
	
	void imprimirExtrato(); 
	
}
