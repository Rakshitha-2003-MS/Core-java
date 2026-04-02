class Goa {
	
	private String beachNames[] = new String[19];   
	int index;
	
	public boolean addBeach(String beachName){
		boolean isBeachAdded = false;
		
		if(beachName != null && !beachName.isEmpty()){
		
			beachNames[index] = beachName;
			index++;
			
			isBeachAdded = true;
		}
		else{
			System.out.println(beachName+ " Beach name not found!!");
		}
		
		return isBeachAdded;
	}
	
	public void getBeachNames(){
		for(String beachName : beachNames){
			if(beachName != null){
				System.out.println(beachName);
			}
		}
	}
	
	public boolean createBeachNames(String beachNames[], int size){
		boolean isBeachNamesCreated = false;
		
		if(beachNames != null && size == this.beachNames.length){
			this.beachNames = beachNames;
			isBeachNamesCreated = true;
		}else{
			System.out.println("Cannot add beach names.. " + beachNames);
		}
		
		return isBeachNamesCreated;
	}
	
	
	public String getBeachByIndex(int index){
		String beach = null;
		
		if(index < beachNames.length){
			beach = beachNames[index];
		}
		else{
			System.out.println("Index value not found " + index);
		}
		
		return beach;
	}
	
	public int getIndexByBeachName(String beachName){
		
		int index = 0;
		
		for(String name : beachNames){
			if(beachName != null && !beachName.isEmpty()){
				
				if(name != beachName){
					index++;
				}
				else{
					break;
				}
			}
			else{
				System.out.println("Beach name not found " + beachName);
			}
		}
		
		return index;
	}
	
	public boolean updateBeach(String existingName, String updatedName){
		boolean isUpdated = false;
		
		for(int index = 0; index < beachNames.length; index++){
			
			if(updatedName != null && !updatedName.isEmpty()){
				
				if(beachNames[index] == existingName){
					beachNames[index] = updatedName;
					isUpdated = true;
				}
			}
		}
		
		if(isUpdated == false){
			System.out.println(existingName + " not found");
		}
		
		return isUpdated;
	}
	
	public boolean deleteBeach(String beachName){
		boolean isDeleted = false;

		for(int index = 0; index < beachNames.length; index++){
			
			if(beachName != null && !beachName.isEmpty()){
				
				if(beachNames[index] != null && beachNames[index] == beachName){
					beachNames[index] = null;
					isDeleted = true;
					break;
				}
			}
			else{
				System.out.println("Beach name not found " + beachName);
			}
		}

		if(isDeleted == false){
			System.out.println(beachName + " not found");
		}

		return isDeleted;
	}
}