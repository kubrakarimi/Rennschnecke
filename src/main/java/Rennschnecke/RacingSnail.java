package main.java.Rennschnecke;
public class RacingSnail extends RacingAnimal
{
	
	public RacingSnail(final String name, final String breed, final int maxSpeed)
	{
		super(name, breed, maxSpeed);
	}
	
	
	
	@Override
	public void move()
	{
		final SnailMovementType move = SnailMovementType.chooseRandom();
		final int step = move.rollStep();
		addDistance(step);
		System.out.println(getName() + " " + move.actionText() + " " + step + " m");
	}
}
