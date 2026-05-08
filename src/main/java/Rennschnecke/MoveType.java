package main.java.Rennschnecke;
interface MoveType
{
    //@formatter:off
	int minDistance();
	int maxDistance();
	int weight();

	String actionText();
    //@formatter:on

	default int rollStep()
	{
		return Randoms.betweenInclusive(minDistance(), maxDistance());
	}
	
}
