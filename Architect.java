class Architect {
	
	private String interiorDesignNames[] = new String[11];   
	int index;
	
	public boolean addInteriorDesign(String interiorDesignName){
		boolean isDesignAdded = false;
		
		if(interiorDesignName != null && !interiorDesignName.isEmpty()){
		
		interiorDesignNames[index] = interiorDesignName;
		index++;
		
		isDesignAdded = true;
		
	}
	else{
		System.out.println(interiorDesignName+ "Interior design name not found!!");
	}
	
	return isDesignAdded;
	}
	
	public void getInteriorDesignNames(){
		for(String interiorDesignName : interiorDesignNames){
			System.out.println(interiorDesignName);
		}
	}
}
