package main.java.Rennschnecke;
public abstract class RacingObject
{
	protected final String	name;
	protected String		banner;
	protected final int		maxSpeed;
	protected int			totalDistance	= 0;
	
	protected RacingObject(final String name, final int maxSpeed)
	{
		if (name == null || name.isBlank())
			throw new IllegalArgumentException("Name cannot be null or blank");
		if (maxSpeed < 1)
			throw new IllegalArgumentException("maxSpeed must be >= 1");
		this.name = name;
		this.maxSpeed = maxSpeed;
		this.banner = "";
	}
	
	
	
	public String getName()
	{
		return name;
	}
	
	
	
	public String getBanner()
	{
		return banner;
	}
	
	
	
	public void setBanner(final String banner)
	{
		this.banner = banner;
	}
	
	
	
	public int getMaxSpeed()
	{
		return maxSpeed;
	}
	
	
	
	public int getTotalDistance()
	{
		return totalDistance;
	}
	
	
	
	protected void addDistance(final int step)
	{
		totalDistance += Math.max(0, step);
	}
	
	
	
	public void reset()
	{
		totalDistance = 0;
	}
	
	
	

	public abstract void move();
	

}
