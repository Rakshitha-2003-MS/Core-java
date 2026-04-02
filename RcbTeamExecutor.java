class RcbTeamExecutor {

	public static void main(String[] args) {
	
		RcbTeam rcb = new RcbTeam();

		rcb.addPlayer("Virat Kohli");
		rcb.addPlayer("Faf du Plessis");
		rcb.addPlayer("Glenn Maxwell");
		rcb.addPlayer("Rajat Patidar");
		rcb.addPlayer("Mohammed Siraj");
		rcb.addPlayer("Harshal Patel");
		rcb.addPlayer("Dinesh Karthik");
		rcb.addPlayer("Yash Dayal");
		rcb.addPlayer("Will Jacks");
		rcb.addPlayer("Anuj Rawat");
		rcb.addPlayer("Mahipal Lomror");
		rcb.addPlayer("Karn Sharma");
		rcb.addPlayer("Suyash Prabhudessai");
		rcb.addPlayer("Josh Hazlewood");
		rcb.addPlayer("Reece Topley");

		rcb.getPlayerNames();
		
		int playerByIndex = 8;
		String player1 = rcb.getPlayerByIndex(playerByIndex);
		System.out.println("\nThe player in index " + playerByIndex + " is: " + player1);
		
		String indexByPlayer = "Virat Kohli";
		int index = rcb.getIndexByPlayerName(indexByPlayer);
		System.out.println("\nThe index of " + indexByPlayer + " is: " + index);
		
		boolean updatedPlayer = rcb.updatePlayer("Faf du Plessis", "Faf Duplessis");
		System.out.println("\nThe updated player is: " + updatedPlayer);
		
		rcb.getPlayerNames();
		
		boolean deletedPlayer = rcb.deletePlayer("Glenn Maxwell");
		System.out.println("\nThe deleted player is: " + deletedPlayer);
		
		rcb.getPlayerNames();
		
			System.out.println("\nThe player names array values..");
		String playerNames[] = {
					"Virat Kohli", "Faf du Plessis", "Glenn Maxwell", "Rajat Patidar", "Mohammed Siraj",
					"Harshal Patel", "Dinesh Karthik", "Yash Dayal", "Will Jacks", "Anuj Rawat",
					"Mahipal Lomror", "Karn Sharma", "Suyash Prabhudessai", "Josh Hazlewood", "Reece Topley"};
		rcb.createPlayerNames(playerNames, 15);
		
		rcb.getPlayerNames();
	}
}