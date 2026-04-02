class PetShopExecutor {

	public static void main(String[] args) {
	
		PetShop shop = new PetShop();

		shop.addPetAccessory("Pet Collar");
		shop.addPetAccessory("Pet Leash");
		shop.addPetAccessory("Pet Harness");
		shop.addPetAccessory("Pet Bed");
		shop.addPetAccessory("Pet Cage");
		shop.addPetAccessory("Pet Carrier");
		shop.addPetAccessory("Pet Food Bowl");
		shop.addPetAccessory("Pet Water Bowl");
		shop.addPetAccessory("Pet Brush");
		shop.addPetAccessory("Pet Shampoo");
		shop.addPetAccessory("Pet Toothbrush");
		shop.addPetAccessory("Pet Toothpaste");
		shop.addPetAccessory("Pet Hoodie");
		shop.addPetAccessory("Pet Jacket");
		shop.addPetAccessory("Pet Toy");
		shop.addPetAccessory("Pet Ball");
		shop.addPetAccessory("Pet Tunnel");
		shop.addPetAccessory("Pet Ramp");
		shop.addPetAccessory("Pet Tag");
		shop.addPetAccessory("Pet ID Card");

		shop.getPetAccessories();
		
		int accessoryByIndex = 3;
		String accessory1 = shop.getPetAccessoryByIndex(accessoryByIndex);
		System.out.println("\nThe accessory in index " + accessoryByIndex + " is: " + accessory1);
		
		String indexByAccessory = "Pet Toy";
		int index = shop.getIndexByPetAccessoryName(indexByAccessory);
		System.out.println("\nThe index of " + indexByAccessory + " is: " + index);
		
		boolean updatedAccessory = shop.updatePetAccessory("Pet Collar", "Dog Collar");
		System.out.println("\nThe updated accessory is: " + updatedAccessory);
		
		shop.getPetAccessories();
		
		boolean deletedAccessory = shop.deletePetAccessory("Pet Cage");
		System.out.println("\nThe deleted accessory is: " + deletedAccessory);
		
		shop.getPetAccessories();
		
		System.out.println("\nThe pet accessories names array values..");
		String petAccessories[] = {
			"Pet Collar", "Pet Leash", "Pet Harness", "Pet Bed", "Pet Cage",
			"Pet Carrier", "Pet Food Bowl", "Pet Water Bowl", "Pet Brush", "Pet Shampoo",
			"Pet Toothbrush", "Pet Toothpaste", "Pet Hoodie", "Pet Jacket", "Pet Toy",
			"Pet Ball", "Pet Tunnel", "Pet Ramp", "Pet Tag", "Pet ID Card"};
		shop.createPetAccessories(petAccessories, 20);
		
		shop.getPetAccessories();
	}
}