class CricBuzExecutor {

	public static void main(String[] args) {
	
		CricBuz cric = new CricBuz();

		cric.addTeamName("India");
		cric.addTeamName("Australia");
		cric.addTeamName("England");
		cric.addTeamName("New Zealand");
		cric.addTeamName("South Africa");
		cric.addTeamName("Pakistan");
		cric.addTeamName("West Indies");
		cric.addTeamName("Sri Lanka");

		cric.getTeamNames();
		
		int teamByIndex = 2;
		String team1 = cric.getTeamNameByIndex(teamByIndex);
		System.out.println("\nThe team in index " + teamByIndex + " is: " + team1);
		
		String indexByTeam = "India";
		int index = cric.getIndexByTeamName(indexByTeam);
		System.out.println("\nThe index of " + indexByTeam + " is: " + index);
		
		boolean updatedTeam = cric.updateTeamName("India", "Team India");
		System.out.println("\nThe updated team is: " + updatedTeam);
		
		cric.getTeamNames();
		
		boolean deletedTeam = cric.deleteTeamName("Pakistan");
		System.out.println("\nThe deleted team is: " + deletedTeam);
		
		cric.getTeamNames();
		
		System.out.println("\nThe team names array values..");
		String teamNames[] = {
			"India", "Australia", "England", "New Zealand",
			"South Africa", "Pakistan", "West Indies", "Sri Lanka"};
		cric.createTeamNames(teamNames, 8);
		
		cric.getTeamNames();
	}
}