class Wonderla {
	
	private String waterGames[] = new String[20];   
	int index;
	
	public boolean addWaterGame(String waterGame){
		boolean isWaterGameAdded = false;
		
		if(waterGame != null && !waterGame.isEmpty()){
		
			waterGames[index] = waterGame;
			index++;
			
			isWaterGameAdded = true;
		}
		else{
			System.out.println(waterGame+ " Water game not found!!");
		}
		
		return isWaterGameAdded;
	}
	
	public void getWaterGames(){
		for(String waterGame : waterGames){
			if(waterGame != null){
				System.out.println(waterGame);
			}
		}
	}
	
	public boolean createWaterGames(String waterGames[], int size){
		boolean isWaterGamesCreated = false;
		
		if(waterGames != null && size == this.waterGames.length){
			this.waterGames = waterGames;
			isWaterGamesCreated = true;
		}
		else{
			System.out.println("Cannot add water games.. " + waterGames);
		}
		
		return isWaterGamesCreated;
	}
	
	public String getWaterGameByIndex(int index){
		String waterGame = null;
		
		if(index < waterGames.length){
			waterGame = waterGames[index];
		}
		else{
			System.out.println("Index not found: " + index);
		}
		
		return waterGame;
	}
	
	public int getIndexByWaterGame(String waterGame){
		
		int index = 0;
		
		for(String name : waterGames){
			
			if(waterGame != null && !waterGame.isEmpty()){
				
				if(name == waterGame){
					break;
				}
				index++;
			}
			else{
				System.out.println("Water game not found " + waterGame);
			}
		}
		
		return index;
	}
	
	public boolean updateWaterGame(String existingName, String updatedName){
		boolean isUpdated = false;
		
		for(int index = 0; index < waterGames.length; index++){
			
			if(updatedName != null && !updatedName.isEmpty()){
				
				if(waterGames[index] == existingName){
					waterGames[index] = updatedName;
					isUpdated = true;
				}
			}
		}
		
		if(isUpdated == false){
			System.out.println(existingName + " not found");
		}
		
		return isUpdated;
	}
	
	public boolean deleteWaterGame(String waterGame){
		boolean isDeleted = false;

		for(int index = 0; index < waterGames.length; index++){
			
			if(waterGame != null && !waterGame.isEmpty()){
				
				if(waterGames[index] != null && waterGames[index] == waterGame){
					waterGames[index] = null;
					isDeleted = true;
					break;
				}
			}
			else{
				System.out.println("Water game not found " + waterGame);
			}
		}

		if(isDeleted == false){
			System.out.println(waterGame + " not found");
		}

		return isDeleted;
	}
}