class ElectricalShopExecutor {

	public static void main(String[] args) {
	
		ElectricalShop shop = new ElectricalShop();

		shop.addAppliance("Fan");
		shop.addAppliance("Tube Light");
		shop.addAppliance("Switch Board");
		shop.addAppliance("Extension Board");
		shop.addAppliance("Lamp");
		shop.addAppliance("LED Bulb");
		shop.addAppliance("Inverter");
		shop.addAppliance("Stabilizer");
		shop.addAppliance("Water Heater");
		shop.addAppliance("Hair Dryer");
		shop.addAppliance("Iron");
		shop.addAppliance("Toaster");
		shop.addAppliance("Mixer Grinder");
		shop.addAppliance("Juicer");
		shop.addAppliance("Water Pump");
		shop.addAppliance("Motor");
		shop.addAppliance("Capacitor");
		shop.addAppliance("Cable Wire");
		shop.addAppliance("Socket");
		shop.addAppliance("Dimmer");

		shop.getAppliances();
		
		int applianceByIndex = 11;
		String appliance1 = shop.getApplianceByIndex(applianceByIndex);
		System.out.println("\nThe appliance in index " + applianceByIndex + " is: " + appliance1);
		
		String indexByAppliance = "Fan";
		int index = shop.getIndexByApplianceName(indexByAppliance);
		System.out.println("\nThe index of " + indexByAppliance + " is: " + index);
		
		boolean updatedAppliance = shop.updateAppliance("Tube Light", "LED Tube Light");
		System.out.println("\nThe updated appliance is: " + updatedAppliance);
		
		shop.getAppliances();
		
		boolean deletedAppliance = shop.deleteAppliance("Iron");
		System.out.println("\nThe deleted appliance is: " + deletedAppliance);
		
		shop.getAppliances();
		
		System.out.println("\nThe appliance names array values..");
		String appliances[] = {
			"Fan", "Tube Light", "Switch Board", "Extension Board", "Lamp",
			"LED Bulb", "Inverter", "Stabilizer", "Water Heater", "Hair Dryer",
			"Iron", "Toaster", "Mixer Grinder", "Juicer", "Water Pump",
			"Motor", "Capacitor", "Cable Wire", "Socket", "Dimmer"};
		shop.createAppliances(appliances, 20);
		
		shop.getAppliances();
	}
}