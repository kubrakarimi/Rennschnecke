package main.java.Rennschnecke;
import java.util.Objects;

public class Bet
{
	private final String	player;
	private final String	competitorName;
	private final int		stake;
	
	public Bet(final String player, final String competitorName, final int stake)
	{
		this.player = player;
		this.competitorName = competitorName;
		this.stake = stake;
	}
	
	
	
	public String getPlayer()
	{
		return player;
	}
	
	
	
	public String getCompetitorName()
	{
		return competitorName;
	}
	
	
	
	public int getStake()
	{
		return stake;
	}
	
	
	
	@Override
	public String toString()
	{
		return String.format("Bet{player='%s', competitor='%s', stake=%d}", player, competitorName, stake);
	}
	
	
	
	@Override
	public boolean equals(final Object o)
	{
		if (!(o instanceof final Bet bet))
			return false;
		return stake == bet.stake && Objects.equals(player, bet.player) && Objects.equals(competitorName, bet.competitorName);
	}
	
	
	
	@Override
	public int hashCode()
	{
		return Objects.hash(player, competitorName, stake);
	}
}
