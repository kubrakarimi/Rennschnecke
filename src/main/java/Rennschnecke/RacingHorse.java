package main.java.Rennschnecke;
public class RacingHorse extends RacingAnimal
{
	public RacingHorse(final String name, final String breed, final int maxSpeed)
	{
		super(name, breed, maxSpeed);
		
	}
	
	
	
	@Override
	public void move()
	{
		final HorseMovementType move = HorseMovementType.chooseRandom();
		final int step = move.rollStep();
		addDistance(step);
		System.out.println(getName() + " " + move.actionText() + " " + step + " m");
	}
	
}
