class StateExecutor {

	public static void main(String[] args) {
	
		State state = new State();

		state.addHighway("NH44");
		state.addHighway("NH48");
		state.addHighway("NH66");
		state.addHighway("NH75");
		state.addHighway("NH-17");
		state.addHighway("NH-4");
		state.addHighway("NH-10");
		state.addHighway("NH-27");
		state.addHighway("NH-544");

		state.getHighwayNames();
		
		int highwayByIndex = 3;
		String highway1 = state.getHighwayByIndex(highwayByIndex);
		System.out.println("\nThe highway in index " + highwayByIndex + " is: " + highway1);
		
		String indexByHighway = "NH48";
		int index = state.getIndexByHighwayName(indexByHighway);
		System.out.println("\nThe index of " + indexByHighway + " is: " + index);
		
		boolean updatedHighway = state.updateHighway("NH44", "NH 44 National Highway");
		System.out.println("\nThe updated highway is: " + updatedHighway);
		
		state.getHighwayNames();
		
		boolean deletedHighway = state.deleteHighway("NH66");
		System.out.println("\nThe deleted highway is: " + deletedHighway);
		
		state.getHighwayNames();
		
		System.out.println("\nThe highway names array values..");
		String highwayNames[] = {
			"NH44", "NH48", "NH66", "NH75", "NH-17", "NH-4", "NH-10", "NH-27", "NH-544"};
		state.createHighwayNames(highwayNames, 9);
		
		state.getHighwayNames();
	}
}