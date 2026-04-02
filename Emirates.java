class Emirates{
	
	private String flightNames[] = new String[5];
	int index;
	
	public boolean createFlightName(String flightName){
		boolean isFlightCreated = false;
		if(flightName != null && !flightName.isEmpty()){
			flightNames[index] = flightName;
			index++;
			isFlightCreated = true;
		}else System.out.println("Flight name not found!!" +flightName);
		
		return isFlightCreated;
	}
	
	public boolean createFlightNames(String flightNames[], int size){
		boolean isFlightnamesCreated = false;
		
			if(flightNames != null && size == this.flightNames.length){
				this.flightNames = flightNames;
				isFlightnamesCreated = true;
			}else System.out.println("Cannot add flight names.." + flightNames);
	
		return isFlightnamesCreated;
	}
	
	public void getFlightName(){
		for(String flight : flightNames){
			System.out.println(flight);
		}
	}
	
	public void getFlightNames(){
		for(String flightName : flightNames){
			System.out.println(flightName);
		}
	}
}
			
		
			
		
	
	