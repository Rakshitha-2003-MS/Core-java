class AirAsia {
	
	private String passengers[] = new String[30];   
	int index;
	
	public boolean addPassenger(String passenger){
		boolean isPassengerAdded = false;
		
		if(passenger != null && !passenger.isEmpty()){
		
			passengers[index] = passenger;
			index++;
			
			isPassengerAdded = true;
		}
		else{
			System.out.println(passenger+ " Passenger name not found!!");
		}
		
		return isPassengerAdded;
	}
	
	public void getPassenger(){
		for(String passenger : passengers){
			if(passenger != null){
				System.out.println(passenger);
			}
		}
	}
		
	public boolean createPassengers(String passengers[], int size){
		boolean isPassengersCreated = false;
			
			if(passengers != null && size == this.passengers.length){
				this.passengers = passengers;
				isPassengersCreated = true;
			}else System.out.println("Cannot add flight names.." + passengers);
		
		return isPassengersCreated;
	}
	
	public void getPassengers(){
		for(String passengerName : passengers){
			if(passengerName != null){
				System.out.println(passengerName);
			}
		}
	}
	
	public String getPassengerByIndex(int index){
		String passenger = null;
		
		if(index < passengers.length){
			passenger = passengers[index];
		}
		else{
			System.out.println("Index value not found " + index);
		}
		
		return passenger;
	}
	
	public int getIndexByPassengerName(String passenger){
		
		int index = 0;
		
		for(String name : passengers){
			if(passenger != null && !passenger.isEmpty()){
				
				if(name != passenger){
					index++;
				}
				else{
					break;
				}
			}
			else{
				System.out.println("Passenger name not found " + passenger);
			}
		}
		
		return index;
	}
	
	public boolean updatePassenger(String existingName, String updatedName){
		boolean isUpdated = false;
		
		for(int index = 0; index < passengers.length; index++){
			
			if(updatedName != null && !updatedName.isEmpty()){
				
				if(passengers[index] == existingName){
					passengers[index] = updatedName;
					isUpdated = true;
				}
			}
		}
		
		if(isUpdated == false){
			System.out.println(existingName + " not found");
		}
		
		return isUpdated;
	}
	
	public boolean deletePassenger(String passenger){
		boolean isDeleted = false;

		for(int index = 0; index < passengers.length; index++){
			
			if(passenger != null && !passenger.isEmpty()){
				
				if(passengers[index] != null && passengers[index] == passenger){
					passengers[index] = null;
					isDeleted = true;
					break;
				}
			}
			else{
				System.out.println("Passenger name not found " + passenger);
			}
		}

		if(isDeleted == false){
			System.out.println(passenger + " not found");
		}

		return isDeleted;
	}
}