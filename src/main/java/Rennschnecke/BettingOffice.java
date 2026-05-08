package main.java.Rennschnecke;

import java.util.ArrayList;
import java.util.List;

public class BettingOffice
{
	
	private final Race		race;
	private final List<Bet>	bets	= new ArrayList<>();
	private final double	factor;
	
	public BettingOffice(final Race race, final double factor)
	{
		this.race = race;
		this.factor = factor;
	}
	
	
	
	private boolean racerExistsInRace(final String name)
	{
		for (final RacingObject r : race.getParticipants())
		{
			if (r.getName().equalsIgnoreCase(name))
			{
				return true;
			}
		}
		return false;
	}
	
	
	
	public void acceptBet(final String competitorName, final int stake, final String player)
	{
		
		if (stake <= 0)
		{
			System.out.println("Bet rejected: stake must be greater than 0.");
			return;
		}
		
		if (!racerExistsInRace(competitorName))
		{
		//	System.out.println("Bet rejected: '" + competitorName + "' is not in this race.");
			System.out.print("Racers are: ");
			for (final RacingObject r : race.getParticipants())
			{
				System.out.print(r.getName() + " ");
			}
			System.out.println();
			return;
		}
		
		final Bet bet = new Bet(player, competitorName, stake);
		bets.add(bet);
		

	}
	
	
	
	public void conductRace()
	{
		if (race == null)
		{
			System.out.println("No race available.");
			return;
		}
		

		final RaceResult result = race.runAndGetWinner();
		
		if (result == null || result.getWinner() == null)
		{
			System.out.println("No winner could be determined.");
			return;
		}
		
		final RacingObject winner = result.getWinner();
		final int winningDistance = result.getWinningDistance();
		
		if (bets.isEmpty())
		{
			System.out.println("\n--- Bets Result ---");
			System.out.println("No bets were placed.");
			System.out.println("Winner of the race: " + winner.getName() + " with " + winningDistance + " m");
			return;
		}
		
		System.out.println("\n--- Bets Result ---");
		
		for (final Bet b : bets)
		{
			final boolean guessedRight = b.getCompetitorName().equalsIgnoreCase(winner.getName());
			
			if (guessedRight)
			{
				final double payout = b.getStake() * factor;
				System.out.println(b.getPlayer() + " WON the bet on " + b.getCompetitorName() +". Stake was " + b.getStake() + "! Payout = " + payout);
			}
			else
			{
				System.out.println(b.getPlayer() + " lost the bet on " + b.getCompetitorName() + ".");
			}
		}

	}
	
	
	
	@Override
	public String toString()
	{
		return String.format("BettingOffice{race=%s, bets=%s, factor=%.2f}", race, bets, factor);
	}
}
