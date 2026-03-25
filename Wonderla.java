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
		System.out.println(waterGame+ "Water game not found!!");
	}
	
	return isWaterGameAdded;
	}
	
	public void getWaterGames(){
		for(String waterGame : waterGames){
			System.out.println(waterGame);
		}
	}
}
