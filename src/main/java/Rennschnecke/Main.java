package main.java.Rennschnecke;

public class Main
{
	public static void main(final String[] args)
	{
		// 1) Animal Race
		final Race animalRace = new Race("Animal Cup", 40);
		
		final RacingSnail flash = new RacingSnail("Flash", "Garden", 5);
		final RacingHorse roach = new RacingHorse("Roach", "Thoroughbred", 50);
		
		flash.setBanner("Go Flash Go!");
		roach.setBanner("Horse Power!");
		
		animalRace.addParticipant(flash);
		animalRace.addParticipant(roach);
		
		final BettingOffice animalOffice = new BettingOffice(animalRace, 2.0);
		
		animalOffice.acceptBet("Benz", 20, "Player1");
		animalOffice.acceptBet("Roach", 20, "Player2");
		
		animalOffice.conductRace();
		
		// 2) Mixed Race
		final Race mixedRace = new Race("Mixed Race Cup", 200);
		
		final RacingSnail flash2 = new RacingSnail("Flash", "Garden", 5);
		final RacingHorse roach2 = new RacingHorse("Roach", "Thoroughbred", 50);
		final RacingCar benz = new RacingCar("Benz", 160, "G63");
		
		benz.startEngine();
		
		mixedRace.addParticipant(flash2);
		mixedRace.addParticipant(roach2);
		mixedRace.addParticipant(benz);
		
		final BettingOffice mixedOffice = new BettingOffice(mixedRace, 2.0);
		
		mixedOffice.acceptBet("Benz", 20, "Player1");
		mixedOffice.acceptBet("Roach", 15, "Player2");
		mixedOffice.acceptBet("Flash", 5, "Player3");
		
		mixedOffice.conductRace();
		
	}
}
