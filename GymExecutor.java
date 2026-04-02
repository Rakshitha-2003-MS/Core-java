class GymExecutor {

	public static void main(String[] workout) {
	
		Gym gym = new Gym();

		gym.addEquipment("Treadmill");
		gym.addEquipment("Elliptical");
		gym.addEquipment("Exercise Bike");
		gym.addEquipment("Rowing Machine");
		gym.addEquipment("Cable Machine");
		gym.addEquipment("Smith Machine");
		gym.addEquipment("Squat Rack");
		gym.addEquipment("Bench Press");
		gym.addEquipment("Leg Press");
		gym.addEquipment("Shoulder Press");
		gym.addEquipment("Lat Pulldown");
		gym.addEquipment("Chest Fly Machine");
		gym.addEquipment("Leg Extension");
		gym.addEquipment("Leg Curl");
		gym.addEquipment("Cable Crossover");
		gym.addEquipment("Barbell Set");

		gym.getEquipments();
		
		int equipmentByIndex = 8;
		String equipment1 = gym.getEquipmentByIndex(equipmentByIndex);
		System.out.println("\nThe equipment in index " + equipmentByIndex + " is: " + equipment1);
		
		String indexByEquipment = "Bench Press";
		int index = gym.getIndexByEquipment(indexByEquipment);
		System.out.println("\nThe index of " + indexByEquipment + " is: " + index);
		
		boolean updatedEquipment = gym.updateEquipment("Treadmill", "Advanced Treadmill");
		System.out.println("\nThe updated equipment is: " + updatedEquipment);
		
		gym.getEquipments();
		
		boolean deletedEquipment = gym.deleteEquipment("Elliptical");
		System.out.println("\nThe deleted equipment is: " + deletedEquipment);
		
		gym.getEquipments();
		
		System.out.println("\nThe equipment array values..");
		String equipments[] = {"Treadmill", "Elliptical", "Exercise Bike", "Rowing Machine",
			"Cable Machine", "Smith Machine", "Squat Rack", "Barbell Set", "Bench Press",
			"Leg Press", "Shoulder Press", "Lat Pulldown", "Chest Fly Machine",
			"Leg Extension", "Leg Curl", "Cable Crossover"};
		gym.createEquipments(equipments, 16);
		
		gym.getEquipments();
	}
}