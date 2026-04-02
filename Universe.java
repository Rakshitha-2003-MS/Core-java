class Universe {
	
	private String galaxies[] = new String[17];   
	int index;
	
	public boolean addGalaxy(String galaxy){
		boolean isGalaxyAdded = false;
		
		if(galaxy != null && !galaxy.isEmpty()){
		
			galaxies[index] = galaxy;
			index++;
			
			isGalaxyAdded = true;
		}
		else{
			System.out.println(galaxy+ " Galaxy name not found!!");
		}
		
		return isGalaxyAdded;
	}
	
	public void getGalaxies(){
		for(String galaxy : galaxies){
			if(galaxy != null){
				System.out.println(galaxy);
			}
		}
	}
	
	public boolean createGalaxies(String galaxies[], int size){
		boolean isGalaxiesCreated = false;
		
		if(galaxies != null && size == this.galaxies.length){
			this.galaxies = galaxies;
			isGalaxiesCreated = true;
		}else{
			System.out.println("Cannot add galaxies.. " + galaxies);
		}
		
		return isGalaxiesCreated;
	}
	
	
	public String getGalaxyByIndex(int index){
		String galaxy = null;
		
		if(index < galaxies.length){
			galaxy = galaxies[index];
		}
		else{
			System.out.println("Index value not found " + index);
		}
		
		return galaxy;
	}
	
	public int getIndexByGalaxyName(String galaxy){
		
		int index = 0;
		
		for(String name : galaxies){
			if(galaxy != null && !galaxy.isEmpty()){
				
				if(name != galaxy){
					index++;
				}
				else{
					break;
				}
			}
			else{
				System.out.println("Galaxy name not found " + galaxy);
			}
		}
		
		return index;
	}
	
	public boolean updateGalaxy(String existingName, String updatedName){
		boolean isUpdated = false;
		
		for(int index = 0; index < galaxies.length; index++){
			
			if(updatedName != null && !updatedName.isEmpty()){
				
				if(galaxies[index] == existingName){
					galaxies[index] = updatedName;
					isUpdated = true;
				}
			}
		}
		
		if(isUpdated == false){
			System.out.println(existingName + " not found");
		}
		
		return isUpdated;
	}
	
	public boolean deleteGalaxy(String galaxy){
		boolean isDeleted = false;

		for(int index = 0; index < galaxies.length; index++){
			
			if(galaxy != null && !galaxy.isEmpty()){
				
				if(galaxies[index] != null && galaxies[index] == galaxy){
					galaxies[index] = null;
					isDeleted = true;
					break;
				}
			}
			else{
				System.out.println("Galaxy name not found " + galaxy);
			}
		}

		if(isDeleted == false){
			System.out.println(galaxy + " not found");
		}

		return isDeleted;
	}
}