class Mobile {

	private String brandNames[] = new String[4];
	int index;
	
	public boolean addMobileBrand(String brandName){
		boolean isBrandAdded = false;
		
		if(brandName!=null && !brandName.isEmpty()){
		
			brandNames[index] = brandName;
			index++;
			
			isBrandAdded = true;
		}
		else{
			System.out.println(brandName + "Brand name not found...");
		}
		
		return isBrandAdded;
	}
	
	public void getBrandNames(){
		for(String brandName : brandNames){
			System.out.println(brandName);
		}
	}
}