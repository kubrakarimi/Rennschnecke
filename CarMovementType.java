package main.java.Rennschnecke;

public enum CarMovementType implements MoveType
{
	//@formatter:off
    STALL         (  0, 0, 1, "is stalled"),
    CRUISE        ( 20, 50, 2, "is cruising"),
    ACCELERATE    ( 50, 100, 4, "is accelerating"),
    TURBO         (100, 180, 3, "uses TURBO mode");
    //@formatter:on
	
	private final int		min, max, weight;
	private final String	text;
	
	CarMovementType(final int min, final int max, final int weight, final String text)
	{
		this.min = min;
		this.max = max;
		this.weight = weight;
		this.text = text;
	}
	
	
	
	public static CarMovementType chooseRandom()
	{
		return Randoms.pickWeighted(values(), CarMovementType::weight);
	}
	
	
	
	@Override
	public int minDistance()
	{
		return this.min;
	}
	
	
	
	@Override
	public int maxDistance()
	{
		return this.max;
	}
	
	
	
	@Override
	public int weight()
	{
		return this.weight;
	}
	
	
	
	@Override
	public String actionText()
	{
		return text;
	}
	
}
