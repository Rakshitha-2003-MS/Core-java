class Gym {
	
	private String equipments[] = new String[16];   
	int index;
	
	public boolean addEquipment(String equipment){
		boolean isEquipmentAdded = false;
		
		if(equipment != null && !equipment.isEmpty()){
		
			equipments[index] = equipment;
			index++;
			
			isEquipmentAdded = true;
		}
		else{
			System.out.println(equipment+ " Equipment not found!!");
		}
		
		return isEquipmentAdded;
	}
	
	public void getEquipments(){
		for(String equipment : equipments){
			if(equipment != null){
				System.out.println(equipment);
			}
		}
	}
	
	public boolean createEquipments(String equipments[], int size){
		boolean isEquipmentsCreated = false;
		
		if(equipments != null && size == this.equipments.length){
			this.equipments = equipments;
			isEquipmentsCreated = true;
		}
		else{
			System.out.println("Cannot add equipments.. " + equipments);
		}
		
		return isEquipmentsCreated;
	}


	public String getEquipmentByIndex(int index){
		String equipment = null;
		
		if(index < equipments.length){
			equipment = equipments[index];
		}
		else{
			System.out.println("Index not found: " + index);
		}
		
		return equipment;
	}
	
	public int getIndexByEquipment(String equipment){
		
		int index = 0;
		
		for(String name : equipments){
			
			if(equipment != null && !equipment.isEmpty()){
				
				if(name == equipment){
					break;
				}
				index++;
			}
			else{
				System.out.println("Equipment not found " + equipment);
			}
		}
		
		return index;
	}
	
	public boolean updateEquipment(String existingName, String updatedName){
		boolean isUpdated = false;
		
		for(int index = 0; index < equipments.length; index++){
			
			if(updatedName != null && !updatedName.isEmpty()){
				
				if(equipments[index] == existingName){
					equipments[index] = updatedName;
					isUpdated = true;
				}
			}
		}
		
		if(isUpdated == false){
			System.out.println(existingName + " not found");
		}
		
		return isUpdated;
	}
	
	public boolean deleteEquipment(String equipment){
		boolean isDeleted = false;

		for(int index = 0; index < equipments.length; index++){
			
			if(equipment != null && !equipment.isEmpty()){
				
				if(equipments[index] != null && equipments[index] == equipment){
					equipments[index] = null;
					isDeleted = true;
					break;
				}
			}
			else{
				System.out.println("Equipment not found " + equipment);
			}
		}

		if(isDeleted == false){
			System.out.println(equipment + " not found");
		}

		return isDeleted;
	}
}