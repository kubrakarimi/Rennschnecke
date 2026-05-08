package main.java.Rennschnecke;
public enum SnailMovementType implements MoveType
{
	//@formatter:off
	REST            (0, 0, 2, "is resting"),
    CRAWL           (1, 3, 6, "is crawling"),
    SLIME_BOOST     (4, 6, 2, "uses SLIME BOOST");
    //@formatter:on 
	private final int		min, max, weight;
	private final String	text;
	
	SnailMovementType(final int min, final int max, final int weight, final String text)
	{
		this.min = min;
		this.max = max;
		this.weight = weight;
		this.text = text;
	}
	
	
	
	public static SnailMovementType chooseRandom()
	{
		return Randoms.pickWeighted(values(), SnailMovementType::weight);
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
