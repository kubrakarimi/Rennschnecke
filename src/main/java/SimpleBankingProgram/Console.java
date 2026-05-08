package main.java.SimpleBankingProgram;

import java.math.BigDecimal;
import java.util.Scanner;



public class Console
{

	final Bank bank = new Bank();

	private final Scanner	scanner	= new Scanner(System.in);


	public void startApp() {

		final boolean running = true;
		System.out.println("=== BANK SYSTEM ===");

		while (running) {
			System.out.println("""
					--------------------
					1. Create account
					2. find account
					3. Deposit
					4. Withdraw
					5. Transfer
					6. Exit
					--------------------
					""");
			System.out.print("Choice: ");

			final int choice = scanner.nextInt();
			scanner.nextLine();

			switch (choice) {
				case 1:
					createAccountUI();
					break;
				case 2:
					findAccountUI();
					break;
				case 3:
					depositUI();
					break;
				case 4:
					withdrawUI();
					break;
				case 5:
					transferUI();
					break;
				case 6:
					System.out.println("Thank you for using the Banking Application.");
					return;
				default:
					System.out.println("Invalid choice. Please choose again.");

//			final String choice = scanner.nextLine();
//
//			switch (choice) {
//				case "1" -> createAccountUI();
//				case "2" -> findAccountUI();
//				case "3" -> depositUI();
//				case "4" -> withdrawUI();
//				case "5" -> transferUI();
//				case "6" -> running = false;
//				default -> System.out.println("Invalid choice");
			}
		}
	}



	private void createAccountUI()
	{
		System.out.print("Username: ");
		final String user = scanner.nextLine();
		System.out.print("Start balance: ");
		final BigDecimal balance = scanner.nextBigDecimal();
		this.bank.createAccount(user,balance);
	}

	private void findAccountUI()
	{
		System.out.print("Username: ");
		final String user = scanner.next();
		this.bank.findAccount(user);
	}

	private void depositUI()
	{
		System.out.print("Username: ");
		final String user = scanner.nextLine();

		System.out.print("Amount: ");
		final BigDecimal amount = scanner.nextBigDecimal();

		this.bank.depositToAccount(user, amount);
	}


	private void withdrawUI()
	{
		System.out.print("Username: ");
		final String user = scanner.nextLine();

		System.out.print("Amount: ");
		final BigDecimal amount = scanner.nextBigDecimal();

		this.bank.withdrawFromAccount(user, amount);
	}


	private void transferUI()
	{
		System.out.print("From: ");
		final String fromAccount = scanner.nextLine();

		System.out.print("To: ");
		final String toAccount = scanner.nextLine();

		System.out.print("Amount: ");
		final BigDecimal amount = scanner.nextBigDecimal();

		this.bank.transferBetweenAccounts(fromAccount, toAccount , amount);
	}


//	private void print(final String action, final BankStatus status)
//	{
//		System.out.println((status == BankStatus.SUCCESS ?
//				"[OK] " : "[FAIL] ")
//				+ action + (status == BankStatus.SUCCESS ? "" : " -> " + status));
//	}
}
