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
		System.out.println(equipment+ "Equipment not found!!");
	}
	
	return isEquipmentAdded;
	}
	
	public void getEquipments(){
		for(String equipment : equipments){
			System.out.println(equipment);
		}
	}
}
