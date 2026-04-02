class Restaurant{

	private String foods[] = new String[5];
	int index;
	
	public boolean addFoodName(String foodName){
	
		boolean isFoodAdded = false;
		if(foodName!=null && !foodName.isEmpty()){
			foods[index] = foodName;
			index++;
			
			isFoodAdded = true;
		}
		else{
			System.out.println(foodName+ "Food name not found!");
		}
		
		return isFoodAdded;
	}
	
	public void getFoods(){
		for(String foodName : foods){
			System.out.println(foodName);
		}
	}
}
		
		