class TravelAgency {
	
	private String places[] = new String[17];   
	int index;
	
	public boolean addPlace(String place){
		boolean isPlaceAdded = false;
		
		if(place != null && !place.isEmpty()){
		
			places[index] = place;
			index++;
			
			isPlaceAdded = true;
		}
		else{
			System.out.println(place+ " Place name not found!!");
		}
		
		return isPlaceAdded;
	}
	
	public void getPlaces(){
		for(String place : places){
			if(place != null){
				System.out.println(place);
			}
		}
	}
	
	public boolean createPlaces(String places[], int size){
		boolean isPlacesCreated = false;
		
		if(places != null && size == this.places.length){
			this.places = places;
			isPlacesCreated = true;
		}else{
			System.out.println("Cannot add places.. " + places);
		}
		
		return isPlacesCreated;
	}
	
	
	public String getPlaceByIndex(int index){
		String place = null;
		
		if(index < places.length){
			place = places[index];
		}
		else{
			System.out.println("Index value not found " + index);
		}
		
		return place;
	}
	
	public int getIndexByPlaceName(String place){
		
		int index = 0;
		
		for(String name : places){
			if(place != null && !place.isEmpty()){
				
				if(name != place){
					index++;
				}
				else{
					break;
				}
			}
			else{
				System.out.println("Place name not found " + place);
			}
		}
		
		return index;
	}
	
	public boolean updatePlace(String existingName, String updatedName){
		boolean isUpdated = false;
		
		for(int index = 0; index < places.length; index++){
			
			if(updatedName != null && !updatedName.isEmpty()){
				
				if(places[index] == existingName){
					places[index] = updatedName;
					isUpdated = true;
				}
			}
		}
		
		if(isUpdated == false){
			System.out.println(existingName + " not found");
		}
		
		return isUpdated;
	}
	
	public boolean deletePlace(String place){
		boolean isDeleted = false;

		for(int index = 0; index < places.length; index++){
			
			if(place != null && !place.isEmpty()){
				
				if(places[index] != null && places[index] == place){
					places[index] = null;
					isDeleted = true;
					break;
				}
			}
			else{
				System.out.println("Place name not found " + place);
			}
		}

		if(isDeleted == false){
			System.out.println(place + " not found");
		}

		return isDeleted;
	}
}