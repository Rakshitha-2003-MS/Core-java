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
			System.out.println(productName+ " Product name not found!!");
		}
		
		return isProductAdded;
	}
	
	public void getProductNames(){
		for(String productName : productNames){
			if(productName != null){
				System.out.println(productName);
			}
		}
	}
	
	public boolean createProductNames(String productNames[], int size){
		boolean isProductNamesCreated = false;
		
		if(productNames != null && size == this.productNames.length){
			this.productNames = productNames;
			isProductNamesCreated = true;
		}else{
			System.out.println("Cannot add product names.. " + productNames);
		}
		
		return isProductNamesCreated;
	}
	
	
	public String getProductByIndex(int index){
		String productName = null;
		
		if(index < productNames.length){
			productName = productNames[index];
		}
		else{
			System.out.println("Index not found: " + index);
		}
		
		return productName;
	}
	
	public int getIndexByProduct(String productName){
		
		int index = 0;
		
		for(String name : productNames){
			
			if(productName != null && !productName.isEmpty()){
				
				if(name == productName){
					break;
				}
				index++;
			}
			else{
				System.out.println("Product name not found " + productName);
			}
		}
		
		return index;
	}
	
	public boolean updateProduct(String existingName, String updatedName){
		boolean isUpdated = false;
		
		for(int index = 0; index < productNames.length; index++){
			
			if(updatedName != null && !updatedName.isEmpty()){
				
				if(productNames[index] == existingName){
					productNames[index] = updatedName;
					isUpdated = true;
				}
			}
		}
		
		if(isUpdated == false){
			System.out.println(existingName + " not found");
		}
		
		return isUpdated;
	}
	
	public boolean deleteProduct(String productName){
		boolean isDeleted = false;

		for(int index = 0; index < productNames.length; index++){
			
			if(productName != null && !productName.isEmpty()){
				
				if(productNames[index] != null && productNames[index] == productName){
					productNames[index] = null;
					isDeleted = true;
					break;
				}
			}
			else{
				System.out.println("Product name not found " + productName);
			}
		}

		if(isDeleted == false){
			System.out.println(productName + " not found");
		}

		return isDeleted;
	}
}