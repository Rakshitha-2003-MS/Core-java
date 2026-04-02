class Phonepe {
	
	private String insuranceNames[] = new String[27];   
	int index;
	
	public boolean addInsuranceName(String insuranceName){
		boolean isInsuranceAdded = false;
		
		if(insuranceName != null && !insuranceName.isEmpty()){
		
			insuranceNames[index] = insuranceName;
			index++;
			
			isInsuranceAdded = true;
		}
		else{
			System.out.println(insuranceName+ " Insurance name not found!!");
		}
		
		return isInsuranceAdded;
	}
	
	public void getInsuranceNames(){
		for(String insuranceName : insuranceNames){
			if(insuranceName != null){
				System.out.println(insuranceName);
			}
		}
	}
	
	
	public boolean createInsuranceNames(String insuranceNames[], int size){
		boolean isInsuranceNamesCreated = false;
		
		if(insuranceNames != null && size == this.insuranceNames.length){
			this.insuranceNames = insuranceNames;
			isInsuranceNamesCreated = true;
		}
		else{
			System.out.println("Cannot add insurance names.. " + insuranceNames);
		}
		
		return isInsuranceNamesCreated;
	}
	
	
	
	public String getInsuranceNameByIndex(int index){
		String insuranceName = null;
		
		if(index < insuranceNames.length){
			insuranceName = insuranceNames[index];
		}
		else{
			System.out.println("Index not found: " + index);
		}
		
		return insuranceName;
	}
	
	public int getIndexByInsuranceName(String insuranceName){
		
		int index = 0;
		
		for(String name : insuranceNames){
			
			if(insuranceName != null && !insuranceName.isEmpty()){
				
				if(name == insuranceName){
					break;
				}
				index++;
			}
			else{
				System.out.println("Insurance name not found " + insuranceName);
			}
		}
		
		return index;
	}
	
	public boolean updateInsuranceName(String existingName, String updatedName){
		boolean isUpdated = false;
		
		for(int index = 0; index < insuranceNames.length; index++){
			
			if(updatedName != null && !updatedName.isEmpty()){
				
				if(insuranceNames[index] == existingName){
					insuranceNames[index] = updatedName;
					isUpdated = true;
				}
			}
		}
		
		if(isUpdated == false){
			System.out.println(existingName + " not found");
		}
		
		return isUpdated;
	}
	
	public boolean deleteInsuranceName(String insuranceName){
		boolean isDeleted = false;

		for(int index = 0; index < insuranceNames.length; index++){
			
			if(insuranceName != null && !insuranceName.isEmpty()){
				
				if(insuranceNames[index] != null && insuranceNames[index] == insuranceName){
					insuranceNames[index] = null;
					isDeleted = true;
					break;
				}
			}
			else{
				System.out.println("Insurance name not found " + insuranceName);
			}
		}

		if(isDeleted == false){
			System.out.println(insuranceName + " not found");
		}

		return isDeleted;
	}
}