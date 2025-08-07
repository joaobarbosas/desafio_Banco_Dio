package application;

public class Main {

	public static void main(String[] args) {

		System.out.println("==================================================");
		System.out.println("===       BEM-VINDO AO BANCO DIGITAL           ===");
		System.out.println("==================================================");
		System.out.println("\nIniciando simulação de operações...\n");

		System.out.println(">>> ETAPA 1: Criando Clientes e Contas...");
		Cliente venilton = new Cliente();
		venilton.setNome("Venilton");

		Cliente gleyson = new Cliente();
		gleyson.setNome("Gleyson");

		Conta contaCorrente = new ContaCorrente(venilton, 500.00);
		Conta contaPoupanca = new ContaPoupanca(gleyson);
		System.out.println("Clientes e contas criados com sucesso!\n");

		System.out.println(">>> ETAPA 2: Depósito Inicial e Extratos...");
		contaCorrente.depositar(100);
		contaPoupanca.depositar(200);

		contaCorrente.imprimirExtrato();
		contaPoupanca.imprimirExtrato();
		System.out.println("--------------------------------------------------\n");

		System.out.println(
				">>> ETAPA 3: Testando Cheque Especial (Titular: " + contaCorrente.getCliente().getNome() + ")");

		System.out.println("Tentando sacar R$ 250.00 da conta corrente...");
		contaCorrente.sacar(250);
		contaCorrente.imprimirExtrato();

		System.out.println("Tentando sacar R$ 500.00 da conta corrente...");
		contaCorrente.sacar(500);
		contaCorrente.imprimirExtrato();
		System.out.println("--------------------------------------------------\n");

		System.out.println(">>> ETAPA 4: Testando Transferência...");
		System.out.println("Transferindo R$ 100.00 da Poupança para a Conta Corrente...");
		contaPoupanca.transferir(100, contaCorrente);

		System.out.println("\n--- Extratos Após Transferência ---");
		contaCorrente.imprimirExtrato();
		contaPoupanca.imprimirExtrato();
		System.out.println("--------------------------------------------------\n");

		System.out.println("==================================================");
		System.out.println("===           SIMULAÇÃO FINALIZADA             ===");
		System.out.println("==================================================");
	}

}