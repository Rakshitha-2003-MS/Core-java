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
			System.out.println(historicalMonument+ " Historical monument not found!!");
		}
		
		return isMonumentAdded;
	}
	
	public void getHistoricalMonuments(){
		for(String historicalMonument : historicalMonuments){
			if(historicalMonument != null){
				System.out.println(historicalMonument);
			}
		}
	}
	
	public boolean createHistoricalMonuments(String historicalMonuments[], int size){
		boolean isHistoricalMonumentsCreated = false;
		
		if(historicalMonuments != null && size == this.historicalMonuments.length){
			this.historicalMonuments = historicalMonuments;
			isHistoricalMonumentsCreated = true;
		}else{
			System.out.println("Cannot add historical monuments.. " + historicalMonuments);
		}
		
		return isHistoricalMonumentsCreated;
	}
	
	
	public String getHistoricalMonumentByIndex(int index){
		String monument = null;
		
		if(index < historicalMonuments.length){
			monument = historicalMonuments[index];
		}
		else{
			System.out.println("Index value not found " + index);
		}
		
		return monument;
	}
	
	public int getIndexByMonumentName(String monumentName){
		
		int index = 0;
		
		for(String name : historicalMonuments){
			if(monumentName != null && !monumentName.isEmpty()){
				
				if(name != monumentName){
					index++;
				}
				else{
					break;
				}
			}
			else{
				System.out.println("Monument name not found " + monumentName);
			}
		}
		
		return index;
	}
	
	public boolean updateHistoricalMonument(String existingName, String updatedName){
		boolean isUpdated = false;
		
		for(int index = 0; index < historicalMonuments.length; index++){
			
			if(updatedName != null && !updatedName.isEmpty()){
				
				if(historicalMonuments[index] == existingName){
					historicalMonuments[index] = updatedName;
					isUpdated = true;
				}
			}
		}
		
		if(isUpdated == false){
			System.out.println(existingName + " not found");
		}
		
		return isUpdated;
	}
	
	public boolean deleteHistoricalMonument(String monumentName){
		boolean isDeleted = false;

		for(int index = 0; index < historicalMonuments.length; index++){
			
			if(monumentName != null && !monumentName.isEmpty()){
				
				if(historicalMonuments[index] != null && historicalMonuments[index] == monumentName){
					historicalMonuments[index] = null;
					isDeleted = true;
					break;
				}
			}
			else{
				System.out.println("Monument name not found " + monumentName);
			}
		}

		if(isDeleted == false){
			System.out.println(monumentName + " not found");
		}

		return isDeleted;
	}
}