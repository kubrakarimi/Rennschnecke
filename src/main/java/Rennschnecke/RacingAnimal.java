package main.java.Rennschnecke;
public abstract class RacingAnimal extends RacingObject
{
	
	private final String breed;
	
	public RacingAnimal(final String name, final String breed, final int maxSpeed)
	{
		super(name, maxSpeed);
		this.breed = breed;
	}
	
	
	
	public String getBreed()
	{
		return this.breed;
	}
	
	
	
	@Override
	public String toString()
	{
		
		return String.format(
				this.getClass().getSimpleName() + "{name='%s', breed='%s', maxSpeed=%d, totalDistance=%d, banner='%s'}",
				getName(), getBreed(), getMaxSpeed(), getTotalDistance(), getBanner());
	}
	
}
