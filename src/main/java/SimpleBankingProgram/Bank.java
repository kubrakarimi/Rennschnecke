package main.java.SimpleBankingProgram;
import static main.java.SimpleBankingProgram.BankStatus.*;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Scanner;


public class Bank
{
	public static final Scanner					scanner		= new Scanner(System.in);

	public final static Map<String, Account>	accounts	= DataToCSV.loadAccounts();

	public Bank() {
	}


	public Account getAccount(final String accountName)
	{
		return accounts.get(accountName);
	}
	
	
	
	public void createAccount(final String user, final BigDecimal balance)
	{
		final Account account = new Account(user, balance);
		accounts.put(user, account);
		System.out.println("New Account created for : " + user + ", balance: " + balance);
		DataToCSV.saveAccounts(accounts);
	}
	
	
	
	public Account findAccount(final String user)
	{
		final Account acc = accounts.get(user);
		if (acc == null)
		{
			System.out.println("Account not found.");
			return acc;
		}
		System.out.println(acc);
		return acc;
	}
	
	
	
	public BankStatus depositToAccount(final String user, final BigDecimal amount)
	{
		final Account account = accounts.get(user);
		if (account == null)
		{
			return ACCOUNT_NOT_FOUND;
		}


		return account.deposit(amount);
	}
	
	
	
	public BankStatus withdrawFromAccount(final String user, final BigDecimal amount)
	{
		final Account account = accounts.get(user);
		if (account == null)
		{
			return ACCOUNT_NOT_FOUND;
		}
		return account.withdraw(amount);
	}
	
	
	
	public BankStatus transferBetweenAccounts(final String fromUser, final String toUser, final BigDecimal amount)
	{
		final Account fromAccount = findAccount(fromUser);
		final Account toAccount = findAccount(toUser);
		
		if (fromAccount != null && toAccount != null && !fromAccount.equals(toAccount))
		{
			fromAccount.transfer(toAccount, amount);
		}
		
		return ACCOUNT_NOT_FOUND;
	}
}
