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
		System.out.println(petAccessory+ "Pet accessory not found!!");
	}
	
	return isAccessoryAdded;
	}
	
	public void getPetAccessories(){
		for(String petAccessory : petAccessorries){
			System.out.println(petAccessory);
		}
	}
}
