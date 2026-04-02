class State {
	
	private String highwayNames[] = new String[9];   
	int index;
	
	public boolean addHighway(String highwayName){
		boolean isHighwayAdded = false;
		
		if(highwayName != null && !highwayName.isEmpty()){
		
			highwayNames[index] = highwayName;
			index++;
			
			isHighwayAdded = true;
		}
		else{
			System.out.println(highwayName+ " Highway name not found!!");
		}
		
		return isHighwayAdded;
	}
	
	public void getHighwayNames(){
		for(String highwayName : highwayNames){
			if(highwayName != null){
				System.out.println(highwayName);
			}
		}
	}
	
	public boolean createHighwayNames(String highwayNames[], int size){
		boolean isHighwayNamesCreated = false;
		
		if(highwayNames != null && size == this.highwayNames.length){
			this.highwayNames = highwayNames;
			isHighwayNamesCreated = true;
		}else{
			System.out.println("Cannot add highway names.. " + highwayNames);
		}
		
		return isHighwayNamesCreated;
	}
	
	public String getHighwayByIndex(int index){
		String highway = null;
		
		if(index < highwayNames.length){
			highway = highwayNames[index];
		}
		else{
			System.out.println("Index value not found " + index);
		}
		
		return highway;
	}
	
	public int getIndexByHighwayName(String highwayName){
		
		int index = 0;
		
		for(String name : highwayNames){
			if(highwayName != null && !highwayName.isEmpty()){
				
				if(name != highwayName){
					index++;
				}
				else{
					break;
				}
			}
			else{
				System.out.println("Highway name not found " + highwayName);
			}
		}
		
		return index;
	}
	
	public boolean updateHighway(String existingName, String updatedName){
		boolean isUpdated = false;
		
		for(int index = 0; index < highwayNames.length; index++){
			
			if(updatedName != null && !updatedName.isEmpty()){
				
				if(highwayNames[index] == existingName){
					highwayNames[index] = updatedName;
					isUpdated = true;
				}
			}
		}
		
		if(isUpdated == false){
			System.out.println(existingName + " not found");
		}
		
		return isUpdated;
	}
	
	public boolean deleteHighway(String highwayName){
		boolean isDeleted = false;

		for(int index = 0; index < highwayNames.length; index++){
			
			if(highwayName != null && !highwayName.isEmpty()){
				
				if(highwayNames[index] != null && highwayNames[index] == highwayName){
					highwayNames[index] = null;
					isDeleted = true;
					break;
				}
			}
			else{
				System.out.println("Highway name not found " + highwayName);
			}
		}

		if(isDeleted == false){
			System.out.println(highwayName + " not found");
		}

		return isDeleted;
	}
}