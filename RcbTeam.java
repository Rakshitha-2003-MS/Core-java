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
			System.out.println(playerName+ " Player name not found!!");
		}
		
		return isPlayerAdded;
	}
	
	public void getPlayerNames(){
		for(String playerName : playerNames){
			if(playerName != null){
				System.out.println(playerName);
			}
		}
	}
	
	public boolean createPlayerNames(String playerNames[], int size){
		boolean isPlayerNamesCreated = false;
		
		if(playerNames != null && size == this.playerNames.length){
			this.playerNames = playerNames;
			isPlayerNamesCreated = true;
		}else{
			System.out.println("Cannot add player names.. " + playerNames);
		}
		
		return isPlayerNamesCreated;
	}

	public String getPlayerByIndex(int index){
		String player = null;
		
		if(index < playerNames.length){
			player = playerNames[index];
		}
		else{
			System.out.println("Index value not found " + index);
		}
		
		return player;
	}
	
	public int getIndexByPlayerName(String playerName){
		
		int index = 0;
		
		for(String name : playerNames){
			if(playerName != null && !playerName.isEmpty()){
				
				if(name != playerName){
					index++;
				}
				else{
					break;
				}
			}
			else{
				System.out.println("Player name not found " + playerName);
			}
		}
		
		return index;
	}
	
	public boolean updatePlayer(String existingName, String updatedName){
		boolean isUpdated = false;
		
		for(int index = 0; index < playerNames.length; index++){
			
			if(updatedName != null && !updatedName.isEmpty()){
				
				if(playerNames[index] == existingName){
					playerNames[index] = updatedName;
					isUpdated = true;
				}
			}
		}
		
		if(isUpdated == false){
			System.out.println(existingName + " not found");
		}
		
		return isUpdated;
	}
	
	public boolean deletePlayer(String playerName){
		boolean isDeleted = false;

		for(int index = 0; index < playerNames.length; index++){
			
			if(playerName != null && !playerName.isEmpty()){
				
				if(playerNames[index] != null && playerNames[index] == playerName){
					playerNames[index] = null;
					isDeleted = true;
					break;
				}
			}
			else{
				System.out.println("Player name not found " + playerName);
			}
		}

		if(isDeleted == false){
			System.out.println(playerName + " not found");
		}

		return isDeleted;
	}
}