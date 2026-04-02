class PetShop {
	
	private String petAccessorries[] = new String[20];   
	int index;
	
	public boolean addPetAccessory(String petAccessory){
		boolean isAccessoryAdded = false;
		
		if(petAccessory != null && !petAccessory.isEmpty()){
		
			petAccessorries[index] = petAccessory;
			index++;
			
			isAccessoryAdded = true;
		}
		else{
			System.out.println(petAccessory+ " Pet accessory not found!!");
		}
		
		return isAccessoryAdded;
	}
	
	public void getPetAccessories(){
		for(String petAccessory : petAccessorries){
			if(petAccessory != null){
				System.out.println(petAccessory);
			}
		}
	}
	
	public boolean createPetAccessories(String petAccessories[], int size){
		boolean isPetAccessoriesCreated = false;
		
		if(petAccessories != null && size == this.petAccessories.length){
			this.petAccessories = petAccessories;
			isPetAccessoriesCreated = true;
		}else{
			System.out.println("Cannot add pet accessories.. " + petAccessories);
		}
		
		return isPetAccessoriesCreated;
	}
	
	
	public String getPetAccessoryByIndex(int index){
		String petAccessory = null;
		
		if(index < petAccessorries.length){
			petAccessory = petAccessorries[index];
		}
		else{
			System.out.println("Index value not found " + index);
		}
		
		return petAccessory;
	}
	
	public int getIndexByPetAccessoryName(String petAccessory){
		
		int index = 0;
		
		for(String name : petAccessorries){
			if(petAccessory != null && !petAccessory.isEmpty()){
				
				if(name != petAccessory){
					index++;
				}
				else{
					break;
				}
			}
			else{
				System.out.println("Pet accessory not found " + petAccessory);
			}
		}
		
		return index;
	}
	
	public boolean updatePetAccessory(String existingName, String updatedName){
		boolean isUpdated = false;
		
		for(int index = 0; index < petAccessorries.length; index++){
			
			if(updatedName != null && !updatedName.isEmpty()){
				
				if(petAccessorries[index] == existingName){
					petAccessorries[index] = updatedName;
					isUpdated = true;
				}
			}
		}
		
		if(isUpdated == false){
			System.out.println(existingName + " not found");
		}
		
		return isUpdated;
	}
	
	public boolean deletePetAccessory(String petAccessory){
		boolean isDeleted = false;

		for(int index = 0; index < petAccessorries.length; index++){
			
			if(petAccessory != null && !petAccessory.isEmpty()){
				
				if(petAccessorries[index] != null && petAccessorries[index] == petAccessory){
					petAccessorries[index] = null;
					isDeleted = true;
					break;
				}
			}
			else{
				System.out.println("Pet accessory not found " + petAccessory);
			}
		}

		if(isDeleted == false){
			System.out.println(petAccessory + " not found");
		}

		return isDeleted;
	}
}