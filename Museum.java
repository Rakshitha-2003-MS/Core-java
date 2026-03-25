class Museum {
	
	private String historicalMonuments[] = new String[16];   
	int index;
	
	public boolean addHistoricalMonument(String historicalMonument){
		boolean isMonumentAdded = false;
		
		if(historicalMonument != null && !historicalMonument.isEmpty()){
		
		historicalMonuments[index] = historicalMonument;
		index++;
		
		isMonumentAdded = true;
		
	}
	else{
		System.out.println(historicalMonument+ "Historical monument not found!!");
	}
	
	return isMonumentAdded;
	}
	
	public void getHistoricalMonuments(){
		for(String historicalMonument : historicalMonuments){
			System.out.println(historicalMonument);
		}
	}
}
