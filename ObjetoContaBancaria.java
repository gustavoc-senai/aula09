package aula09;

import java.util.Scanner;

public class ObjetoContaBancaria {
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner (System.in);
		
		
		System.out.println("SALDO ATUAL: R$");
		ContaBancaria conta = new ContaBancaria (100000.00);
		System.out.println(conta.getSaldo());
		System.out.println("\n");

		System.out.println("VALOR DO DEPÓSITO: R$");
		double valorDeposito = scanner.nextDouble();
		conta.depositar(valorDeposito);
		System.out.println("\n");
		
		System.out.println("VALOR DO SAQUE: R$");
		double valorSaque = scanner.nextDouble();
		conta.sacar(valorSaque);
		
		System.out.println("SALDO ATUAL: R$");
		System.out.println(conta.getSaldo());
		scanner.close();
		
	}
}
