package main.java.SimpleBankingProgram;

import static main.java.SimpleBankingProgram.BankStatus.*;
import static main.java.SimpleBankingProgram.Bank.accounts;

import java.math.BigDecimal;
import java.util.Objects;


public class Account
{

	public final String	username;
	public  BigDecimal		balance;
	
	public Account(final String user, final BigDecimal balance)
	{
		this.username = user;
		this.balance = balance;
		
	}



	public BankStatus deposit(final BigDecimal amount)
	{
		if (amount.compareTo(BigDecimal.ZERO) > 0)
		{
			balance = balance.add(amount);
			System.out.println("Amount deposited to : " + this.username + " , actual balance: " + balance);
			DataToCSV.saveAccounts(accounts);
		}
		return INVALID_AMOUNT;
	}
	
	
	
	public BankStatus withdraw(final BigDecimal amount)
	{
		if (amount.compareTo(BigDecimal.ZERO) <= 0)
		{
			return INVALID_AMOUNT;
		}
		else if (balance.compareTo(amount) < 0)
		{
			return INSUFFICIENT_BALANCE;
		}
		else
		{
			balance = balance.subtract(amount);
			System.out.println("Amount withdrawn from : " + this.username + " , actual balance: " + balance);
			DataToCSV.saveAccounts(accounts);
			return SUCCESS;
		}
	}
	
	
	
	public BankStatus transfer(final Account user, final BigDecimal amount)
	{
		if (amount.compareTo(this.balance) <= 0)
		{
			this.withdraw(amount);
			user.deposit(amount);
			System.out.println("Transferred. New Balance: " + this.balance);
			DataToCSV.saveAccounts(accounts);
		}
		else
		{
			return INSUFFICIENT_BALANCE;
		}
		return (SUCCESS);
	}
	
	
	
	public String getUsername()
	{
		return username;
	}
	
	
	
	public BigDecimal getBalance()
	{
		return balance;
	}
	
	
	
	@Override
	public String toString()
	{
		return username + " (Balance: " + balance + ")";
	}
	
	
	
	@Override
	public boolean equals(final Object object)
	{
		if (this == object)
			return true;
		if (!(object instanceof Account))
			return false;
		final Account account = (Account) object;
		return Objects.equals(username, account.username);
	}
	
	
	
	@Override
	public int hashCode()
	{
		return Objects.hash(username);
	}

	public String toCSV()
	{
		return this.username + "," + this.balance;
	}
}
