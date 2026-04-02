class ElectricalShop {
	
	private String appliances[] = new String[20];   
	int index;
	
	public boolean addAppliance(String appliance){
		boolean isApplianceAdded = false;
		
		if(appliance != null && !appliance.isEmpty()){
		
			appliances[index] = appliance;
			index++;
			
			isApplianceAdded = true;
		}
		else{
			System.out.println(appliance+ " Appliance not found!!");
		}
		
		return isApplianceAdded;
	}
	
	public void getAppliances(){
		for(String appliance : appliances){
			if(appliance != null){
				System.out.println(appliance);
			}
		}
	}
	
	public boolean createAppliances(String appliances[], int size){
		boolean isAppliancesCreated = false;
		
		if(appliances != null && size == this.appliances.length){
			this.appliances = appliances;
			isAppliancesCreated = true;
		}else{
			System.out.println("Cannot add appliances.. " + appliances);
		}
		
		return isAppliancesCreated;
	}
	
	
	public String getApplianceByIndex(int index){
		String appliance = null;
		
		if(index < appliances.length){
			appliance = appliances[index];
		}
		else{
			System.out.println("Index value not found " + index);
		}
		
		return appliance;
	}
	
	public int getIndexByApplianceName(String appliance){
		
		int index = 0;
		
		for(String name : appliances){
			if(appliance != null && !appliance.isEmpty()){
				
				if(name != appliance){
					index++;
				}
				else{
					break;
				}
			}
			else{
				System.out.println("Appliance not found " + appliance);
			}
		}
		
		return index;
	}
	
	public boolean updateAppliance(String existingName, String updatedName){
		boolean isUpdated = false;
		
		for(int index = 0; index < appliances.length; index++){
			
			if(updatedName != null && !updatedName.isEmpty()){
				
				if(appliances[index] == existingName){
					appliances[index] = updatedName;
					isUpdated = true;
				}
			}
		}
		
		if(isUpdated == false){
			System.out.println(existingName + " not found");
		}
		
		return isUpdated;
	}
	
	public boolean deleteAppliance(String appliance){
		boolean isDeleted = false;

		for(int index = 0; index < appliances.length; index++){
			
			if(appliance != null && !appliance.isEmpty()){
				
				if(appliances[index] != null && appliances[index] == appliance){
					appliances[index] = null;
					isDeleted = true;
					break;
				}
			}
			else{
				System.out.println("Appliance not found " + appliance);
			}
		}

		if(isDeleted == false){
			System.out.println(appliance + " not found");
		}

		return isDeleted;
	}
}