package main.java.Rennschnecke;

import java.util.ArrayList;
import java.util.List;

public class Race
{
	
	private final String				name;
	private final int					trackLength;
	private final List<RacingObject>	participants;
	
	public Race(final String name, final int trackLength)
	{
		this.name = name;
		this.trackLength = trackLength;
		this.participants = new ArrayList<>();
	}
	
	
	
	public boolean addParticipant(final RacingObject racer)
	{
		if (racer == null)
		{
			System.out.println("Invalid: participant cannot be null.");
			return false;
		}
		if (participants.contains(racer))
		{
			System.out.println(racer.getName() + " is already in the race!");
			return false;
		}
		participants.add(racer);
		return true;
	}
	
	
	
	public void removeByName(final String name)
	{
		participants.removeIf(p -> p.getName().equalsIgnoreCase(name));
	}
	
	
	
	public List<RacingObject> getParticipants()
	{
		return participants;
	}
	
	
	
	private void letEveryoneMove()
	{
		for (final RacingObject p : participants)
		{
			p.move();
		}
	}
	
	
	
	private RaceResult determineWinner()
	{
		RacingObject currentWinner = null;
		int maxDistance = 0;
		
		for (final RacingObject p : participants)
		{
			final int distance = p.getTotalDistance();
			
			if (distance >= trackLength && distance > maxDistance)
			{
				currentWinner = p;
				maxDistance = distance;
			}
		}
		
		if (currentWinner == null)
		{
			return null;
		}
		
		return new RaceResult(currentWinner, maxDistance);
	}
	
	
	
	public RaceResult runAndGetWinner()
	{
		RaceResult result = null;
		int round = 0;
		
		System.out.println("\n--- Race is starting ---");
		
		while (result == null)
		{
			round++;
			System.out.println("\nRound " + round);
			
			letEveryoneMove();
			
			result = determineWinner();
		}
		
		System.out.println("\n*** Winner: " + result.getWinner().getName() + " with " + result.getWinningDistance() + " m ***");
		
		return result;
	}
	
	
	
	@Override
	public String toString()
	{
		return String.format("Race{name='%s', trackLength=%d, participants=%s}", name, trackLength, participants);
	}
}
