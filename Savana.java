class Savana{
    
	SavanaVehicle vehicles[] = new SavanaVehicle[19];
	int index;
	
	public boolean addVehicle(SavanaVehicle savanaVehicle){
		boolean isVehicleAdded = false;
		
		boolean isIdValid = false;
		boolean isModelValid = false;
		boolean isEngineValid = false;
		boolean isTransmissionValid = false;
		boolean isSeatingValid = false;
		boolean isPriceValid = false;
		boolean isDriveTypeValid = false;
		boolean isFuelTypeValid = false;
		
		int vId = savanaVehicle.getVehicleId();
		if(vId >0){
			isIdValid = true;
		}
		
		String model = savanaVehicle.getModel();
		if(model != null && !model.isEmpty()){
			isModelValid = true;
		}else{
			System.out.println("Model not valid");
		}
		
		String engine = savanaVehicle.getEngine();
		if(engine != null && !engine.isEmpty()){
			isEngineValid = true;
		}else{
			System.out.println("Engine not valid");
		}
		
		String transmission = savanaVehicle.getTransmission();
		if(transmission != null && !transmission.isEmpty()){
			isTransmissionValid = true;
		}else{
			System.out.println("Transmission not valid");
		}
		
		String seating = savanaVehicle.getSeating();
		if(seating != null && !seating.isEmpty()){
			isSeatingValid = true;
		}else{
			System.out.println("Seating not valid");
		}
		
		double price = savanaVehicle.getPrice();
		if(price >0){
			isPriceValid = true;
		}else{
			System.out.println("Price not valid");
		}
		
		String driveType = savanaVehicle.getDriveType();
		if(driveType != null && !driveType.isEmpty()){
			isDriveTypeValid = true;
		}else{
			System.out.println("Drive type not valid");
		}
		
		String fuelType = savanaVehicle.getFuelType();
		if(fuelType != null && !fuelType.isEmpty()){
			isFuelTypeValid = true;
		}else{
			System.out.println("Fuel type not valid");
		}
		
		if(isIdValid == true && isModelValid == true && isEngineValid == true && isTransmissionValid == true && 
		   isSeatingValid == true && isPriceValid == true && isDriveTypeValid == true && isFuelTypeValid == true){
			this.vehicles[index++] = savanaVehicle;
			isVehicleAdded = true;
		}
		
		return isVehicleAdded;
	}
	
	public void getVehicleDetails(){
		
		System.out.println("Fetching Savana Vehicle Details...........");
		
		for(SavanaVehicle savanaVehicle : vehicles){
			if(savanaVehicle != null){
				System.out.println("------------------------------------------");
				System.out.println("Vehicle id is : " + savanaVehicle.getVehicleId());
				System.out.println("Model is : " + savanaVehicle.getModel());
				System.out.println("Engine is : " + savanaVehicle.getEngine());
				System.out.println("Transmission is : " + savanaVehicle.getTransmission());
				System.out.println("Seating is : " + savanaVehicle.getSeating());
				System.out.println("Price is : $" + savanaVehicle.getPrice());
				System.out.println("Drive type is : " + savanaVehicle.getDriveType());
				System.out.println("Fuel type is : " + savanaVehicle.getFuelType());
				System.out.println("------------------------------------------");
			}
		}
	}
}