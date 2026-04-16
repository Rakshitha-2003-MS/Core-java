class HM{
    
	ProductItem items[] = new ProductItem[19];
	int index;
	
	public boolean addProductItem(ProductItem productItem){
		boolean isItemAdded = false;
		
		boolean isIdValid = false;
		boolean isNameValid = false;
		boolean isCategoryValid = false;
		boolean isSizeValid = false;
		boolean isColorValid = false;
		boolean isPriceValid = false;
		boolean isMaterialValid = false;
		boolean isCollectionValid = false;
		
		int iId = productItem.getItemId();
		if(iId >0){
			isIdValid = true;
		}
		
		String name = productItem.getItemName();
		if(name != null && !name.isEmpty()){
			isNameValid = true;
		}else{
			System.out.println("Item name not valid");
		}
		
		String category = productItem.getCategory();
		if(category != null && !category.isEmpty()){
			isCategoryValid = true;
		}else{
			System.out.println("Category not valid");
		}
		
		String size = productItem.getSize();
		if(size != null && !size.isEmpty()){
			isSizeValid = true;
		}else{
			System.out.println("Size not valid");
		}
		
		String color = productItem.getColor();
		if(color != null && !color.isEmpty()){
			isColorValid = true;
		}else{
			System.out.println("Color not valid");
		}
		
		double price = productItem.getPrice();
		if(price >0){
			isPriceValid = true;
		}else{
			System.out.println("Price not valid");
		}
		
		String material = productItem.getMaterial();
		if(material != null && !material.isEmpty()){
			isMaterialValid = true;
		}else{
			System.out.println("Material not valid");
		}
		
		String collection = productItem.getCollection();
		if(collection != null && !collection.isEmpty()){
			isCollectionValid = true;
		}else{
			System.out.println("Collection not valid");
		}
		
		if(isIdValid == true && isNameValid == true && isCategoryValid == true && isSizeValid == true && 
		   isColorValid == true && isPriceValid == true && isMaterialValid == true && isCollectionValid == true){
			this.items[index++] = productItem;
			isItemAdded = true;
		}
		
		return isItemAdded;
	}
	
	public void getProductItems(){
		
		System.out.println("Fetching H&M Product Items...........");
		
		for(ProductItem productItem : items){
			if(productItem != null){
				System.out.println("------------------------------------------");
				System.out.println("Item id is : " + productItem.getItemId());
				System.out.println("Item name is : " + productItem.getItemName());
				System.out.println("Category is : " + productItem.getCategory());
				System.out.println("Size is : " + productItem.getSize());
				System.out.println("Color is : " + productItem.getColor());
				System.out.println("Price is : $" + productItem.getPrice());
				System.out.println("Material is : " + productItem.getMaterial());
				System.out.println("Collection is : " + productItem.getCollection());
				System.out.println("------------------------------------------");
			}
		}
	}
}