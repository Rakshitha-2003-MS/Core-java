class State {
	
	private String highwayNames[] = new String[9];   
	int index;
	
	public boolean addHighway(String highwayName){
		boolean isHighwayAdded = false;
		
		if(highwayName != null && !highwayName.isEmpty()){
		
		highwayNames[index] = highwayName;
		index++;
		
		isHighwayAdded = true;
		
	}
	else{
		System.out.println(highwayName+ "Highway name not found!!");
	}
	
	return isHighwayAdded;
	}
	
	public void getHighwayNames(){
		for(String highwayName : highwayNames){
			System.out.println(highwayName);
		}
	}
}
