package main.java.Rennschnecke;
public class RaceResult
{
	
	private final RacingObject	winner;
	private final int			winningDistance;
	
	public RaceResult(final RacingObject winner, final int winningDistance)
	{
		this.winner = winner;
		this.winningDistance = winningDistance;
	}
	
	
	
	public RacingObject getWinner()
	{
		return winner;
	}
	
	
	
	public int getWinningDistance()
	{
		return winningDistance;
	}
}
