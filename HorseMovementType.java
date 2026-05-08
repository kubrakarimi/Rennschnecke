package main.java.Rennschnecke;
public enum HorseMovementType implements MoveType
{
	
	//@formatter:off
    WALK        ( 1,  5, 1, "is walking"),
    TROT        ( 5, 15, 3, "is trotting"),
    CANTER      (15, 25, 4, "is cantering"),
    GALLOP      (25, 45, 2, "is galloping");
    //@formatter:on
	
	private final int		min, max, weight;
	private final String	text;
	
	HorseMovementType(final int min, final int max, final int weight, final String text)
	{
		this.min = min;
		this.max = max;
		this.weight = weight;
		this.text = text;
	}
	
	
	
	public static HorseMovementType chooseRandom()
	{
		return Randoms.pickWeighted(values(), HorseMovementType::weight);
	}
	
	
	
	@Override
	public int minDistance()
	{
		return min;
	}
	
	
	
	@Override
	public int maxDistance()
	{
		return max;
	}
	
	
	
	@Override
	public int weight()
	{
		return weight;
	}
	
	
	
	@Override
	public String actionText()
	{
		return text;
	}
}
