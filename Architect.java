class Architect {
	
	private String interiorDesignNames[] = new String[11];   
	int index;
	
	public boolean addInteriorDesign(String interiorDesignName){
		boolean isDesignAdded = false;
		
		if(interiorDesignName != null && !interiorDesignName.isEmpty()){
		
			interiorDesignNames[index] = interiorDesignName;
			index++;
			
			isDesignAdded = true;
		}
		else{
			System.out.println(interiorDesignName+ " Interior design name not found!!");
		}
		
		return isDesignAdded;
	}
	
	public void getInteriorDesignNames(){
		for(String interiorDesignName : interiorDesignNames){
			if(interiorDesignName != null){
				System.out.println(interiorDesignName);
			}
		}
	}
	
	public boolean createInteriorDesignNames(String interiorDesignNames[], int size){
		boolean isInteriorDesignNamesCreated = false;
		
		if(interiorDesignNames != null && size == this.interiorDesignNames.length){
			this.interiorDesignNames = interiorDesignNames;
			isInteriorDesignNamesCreated = true;
		}else{
			System.out.println("Cannot add interior design names.. " + interiorDesignNames);
		}
		
		return isInteriorDesignNamesCreated;
	}
	
	public String getInteriorDesignByIndex(int index){
		String design = null;
		
		if(index < interiorDesignNames.length){
			design = interiorDesignNames[index];
		}
		else{
			System.out.println("Index value not found " + index);
		}
		
		return design;
	}
	
	public int getIndexByInteriorDesignName(String designName){
		
		int index = 0;
		
		for(String name : interiorDesignNames){
			if(designName != null && !designName.isEmpty()){
				
				if(name != designName){
					index++;
				}
				else{
					break;
				}
			}
			else{
				System.out.println("Interior design name not found " + designName);
			}
		}
		
		return index;
	}
	
	public boolean updateInteriorDesign(String existingName, String updatedName){
		boolean isUpdated = false;
		
		for(int index = 0; index < interiorDesignNames.length; index++){
			
			if(updatedName != null && !updatedName.isEmpty()){
				
				if(interiorDesignNames[index] == existingName){
					interiorDesignNames[index] = updatedName;
					isUpdated = true;
				}
			}
		}
		
		if(isUpdated == false){
			System.out.println(existingName + " not found");
		}
		
		return isUpdated;
	}
	
	public boolean deleteInteriorDesign(String designName){
		boolean isDeleted = false;

		for(int index = 0; index < interiorDesignNames.length; index++){
			
			if(designName != null && !designName.isEmpty()){
				
				if(interiorDesignNames[index] != null && interiorDesignNames[index] == designName){
					interiorDesignNames[index] = null;
					isDeleted = true;
					break;
				}
			}
			else{
				System.out.println("Interior design name not found " + designName);
			}
		}

		if(isDeleted == false){
			System.out.println(designName + " not found");
		}

		return isDeleted;
	}
}