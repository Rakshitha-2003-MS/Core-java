class ECommerce {
	
	private String productNames[] = new String[26];   
	int index;
	
	public boolean addProduct(String productName){
		boolean isProductAdded = false;
		
		if(productName != null && !productName.isEmpty()){
		
		productNames[index] = productName;
		index++;
		
		isProductAdded = true;
		
	}
	else{
		System.out.println(productName+ "Product name not found!!");
	}
	
	return isProductAdded;
	}
	
	public void getProductNames(){
		for(String productName : productNames){
			System.out.println(productName);
		}
	}
}
