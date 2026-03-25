class Goa {
	
	private String beachNames[] = new String[19];   
	int index;
	
	public boolean addBeach(String beachName){
		boolean isBeachAdded = false;
		
		if(beachName != null && !beachName.isEmpty()){
		
		beachNames[index] = beachName;
		index++;
		
		isBeachAdded = true;
		
	}
	else{
		System.out.println(beachName+ "Beach name not found!!");
	}
	
	return isBeachAdded;
	}
	
	public void getBeachNames(){
		for(String beachName : beachNames){
			System.out.println(beachName);
		}
	}
}
