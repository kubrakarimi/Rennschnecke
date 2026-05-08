package main.java.Rennschnecke;
public class RacingCar extends RacingObject
{
	
	private final String		model;
	private int					fuelLevel;
	private boolean				engineOn;
	
	private static final int	FULL_FUEL	= 100;
	
	public RacingCar(final String name, final int maxSpeed, final String model)
	{
		super(name, maxSpeed);
		this.model = model;
		this.fuelLevel = FULL_FUEL;
		this.engineOn = false;
	}
	
	
	
	@Override
	public void move()
	{
		if (!engineOn)
		{
			System.out.println(getName() + " cannot move (engine is off).");
			return;
		}
		if (fuelLevel <= 0)
		{
			System.out.println(getName() + " cannot move (out of fuel).");
			return;
		}
		
		final CarMovementType move = CarMovementType.chooseRandom();
		final int step = move.rollStep();
		addDistance(step);
		
		fuelLevel -= Math.max(1, step / 10);
		if (fuelLevel < 0)
			fuelLevel = 0;
		
		System.out.println(getName() + " " + move.actionText() + " " + step + " m. Fuel left: " + fuelLevel + "%");
	}
	
	
	
	public void startEngine()
	{
		if (!engineOn)
		{
			engineOn = true;
			System.out.println(getName() + " engine started.");
		}
	}
	
	
	
	public void stopEngine()
	{
		if (engineOn)
		{
			engineOn = false;
			System.out.println(getName() + " engine stopped.");
		}
	}
	
	
	
	public void refuel()
	{
		fuelLevel = FULL_FUEL;
		System.out.println(getName() + " refueled to 100%.");
	}
	
	
	
	@Override
	public String toString()
	{
		return String.format("%s{name='%s', model='%s', maxSpeed=%d, totalDistance=%d, fuel=%d%%}", getClass().getSimpleName(),
				getName(), model, getMaxSpeed(), getTotalDistance(), fuelLevel);
	}
}
