class WonderlaExecutor {

	public static void main(String[] args) {
	
		Wonderla wonderla = new Wonderla();

		wonderla.addWaterGame("Twister");
		wonderla.addWaterGame("Boomerang");
		wonderla.addWaterGame("Anaconda");
		wonderla.addWaterGame("Tornado");
		wonderla.addWaterGame("Speed Slide");
		wonderla.addWaterGame("Boomerang Slide");
		wonderla.addWaterGame("Canyon");
		wonderla.addWaterGame("Raft Ride");
		wonderla.addWaterGame("Surf Pool");
		wonderla.addWaterGame("Lazy River");
		wonderla.addWaterGame("Wave Pool");
		wonderla.addWaterGame("Tornado Slide");
		wonderla.addWaterGame("Crazy River");
		wonderla.addWaterGame("Body Slide");
		wonderla.addWaterGame("Super Slide");
		wonderla.addWaterGame("Sega Slide");
		wonderla.addWaterGame("Family Slide");
		wonderla.addWaterGame("Mini Slide");
		wonderla.addWaterGame("Water Cannon");
		wonderla.addWaterGame("Water Play Area");

		wonderla.getWaterGames();
		
		int gameByIndex = 6;
		String game1 = wonderla.getWaterGameByIndex(gameByIndex);
		System.out.println("\nThe water game in index " + gameByIndex + " is: " + game1);
		
		String indexByGame = "Wave Pool";
		int index = wonderla.getIndexByWaterGame(indexByGame);
		System.out.println("\nThe index of " + indexByGame + " is: " + index);
		
		boolean updatedGame = wonderla.updateWaterGame("Twister", "Twister Pro");
		System.out.println("\nThe updated game is: " + updatedGame);
		
		wonderla.getWaterGames();
		
		boolean deletedGame = wonderla.deleteWaterGame("Lazy River");
		System.out.println("\nThe deleted game is: " + deletedGame);
		
		wonderla.getWaterGames();
		
		System.out.println("\nThe water games array values..");
		String waterGames[] = {
			"Twister", "Boomerang", "Anaconda", "Tornado", "Speed Slide",
			"Boomerang Slide", "Canyon", "Raft Ride", "Surf Pool", "Lazy River",
			"Wave Pool", "Tornado Slide", "Crazy River", "Body Slide", "Super Slide",
			"Sega Slide", "Family Slide", "Mini Slide", "Water Cannon", "Water Play Area"
		};
		wonderla.createWaterGames(waterGames, 20);
		
		wonderla.getWaterGames();
	}
}