package main.java.Rennschnecke;
import java.util.function.ToIntFunction;

final class Randoms
{
	
	private Randoms()
	{
	}
	
	
	
	static int betweenInclusive(final int min, final int max)
	{
		if (max < min)
			return min;
		return (int) (Math.random() * (max - min + 1)) + min;
	}
	
	
	
	static <T> T pickWeighted(final T[] items, final ToIntFunction<T> weightFn)
	{
		int total = 0;
		for (final T it : items)
			total += Math.max(0, weightFn.applyAsInt(it));
		if (total <= 0)
			return items[0]; // safe fallback
			
		int r = betweenInclusive(1, total); // 1..total
		int cum = 0;
		for (T it : items)
		{
			cum += Math.max(0, weightFn.applyAsInt(it));
			if (r <= cum)
				return it;
		}
		return items[items.length - 1]; // defensive fallback
	}
}
