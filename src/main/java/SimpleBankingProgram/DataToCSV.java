package main.java.SimpleBankingProgram;

import java.io.*;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.*;


public class DataToCSV
{
	private static final Path FILE = Path.of("bankSystem.csv");
	
	public static Map<String, Account> loadAccounts()
	{
		final Map<String, Account> accounts = new HashMap<>();
		
		try (final BufferedReader fileReader = new BufferedReader(new FileReader(FILE.toFile())))
		{
			String line;
			while ((line = fileReader.readLine()) != null)
			{
				if (line.equals("username,balance"))
				{
					continue;
				}
				if (line.isEmpty())
					continue;
				
				final String[] parts = line.split(",", -1);
				if (parts.length < 2)
					continue;
				
				final String username = parts[0];
				
				final BigDecimal balance = new BigDecimal(parts[parts.length - 1]);
				
				accounts.put(username, new Account(username, balance));
			}
		}
		catch (final IOException e)
		{
			System.err.println("Ignore error " + e.getMessage());
		}
		
		return (accounts);
	}
	
	
	
	public static void saveAccounts(final Map<String, Account> accounts)
	{
		final Path tmp = Path.of("bankSystem.csv");
		
		try (final BufferedWriter writer = Files.newBufferedWriter(tmp, StandardCharsets.UTF_8, StandardOpenOption.CREATE))
		{
			writer.write("username,balance\n");
			
			for (final Map.Entry<String, Account> entry : accounts.entrySet())
			{
				try
				{
					writer.write(entry.getKey());
					writer.write(",");
					writer.write(entry.getValue().getBalance().toString() + "\n");
				}
				catch (final Exception e)
				{
					e.printStackTrace();
				}
			}
			
			Files.move(tmp, FILE, StandardCopyOption.REPLACE_EXISTING);
		}
		catch (final Exception e)
		{
			e.printStackTrace();
		}
	}
}
