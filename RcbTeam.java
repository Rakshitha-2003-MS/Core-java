class RcbTeam {
	
	private String playerNames[] = new String[15];   
	int index;
	
	public boolean addPlayer(String playerName){
		boolean isPlayerAdded = false;
		
		if(playerName != null && !playerName.isEmpty()){
		
		playerNames[index] = playerName;
		index++;
		
		isPlayerAdded = true;
		
	}
	else{
		System.out.println(playerName+ "Player name not found!!");
	}
	
	return isPlayerAdded;
	}
	
	public void getPlayerNames(){
		for(String playerName : playerNames){
			System.out.println(playerName);
		}
	}
}
