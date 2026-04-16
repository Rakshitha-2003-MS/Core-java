class Myntra{
    
	Product products[] = new Product[19];
	int index;
	
	public boolean addProduct(Product product){
		boolean isProductAdded = false;
		
		boolean isPidValid = false;
		boolean isPNameValid = false;
		boolean isBrandValid = false;
		boolean isCategoryValid = false;
		boolean isPriceValid = false;
		boolean isSizeValid = false;
		boolean isColorValid = false;
		
		int pId = product.getProductId();
		if(pId > 0){
			isPidValid = true;
		}
		
		String pName = product.getProductName();
		if(pName != null && !pName.isEmpty()){
			isPNameValid = true;
		}else{
			System.out.println("Product name not valid");
		}
		
		String brand = product.getBrand();
		if(brand != null && !brand.isEmpty()){
			isBrandValid = true;
		}else{
			System.out.println("Brand not valid");
		}
		
		String category = product.getCategory();
		if(category != null && !category.isEmpty()){
			isCategoryValid = true;
		}else{
			System.out.println("Category not valid");
		}
		
		double price = product.getPrice();
		if(price > 0){
			isPriceValid = true;
		}else{
			System.out.println("Price not valid");
		}
		
		String size = product.getSize();
		if(size != null && !size.isEmpty()){
			isSizeValid = true;
		}else{
			System.out.println("Size not valid");
		}
		
		String color = product.getColor();
		if(color != null && !color.isEmpty()){
			isColorValid = true;
		}else{
			System.out.println("Color not valid");
		}
		
		if(isPidValid == true && isPNameValid == true && isBrandValid == true && isCategoryValid == true && isPriceValid == true && isSizeValid == true && isColorValid == true){
			this.products[index++] = product;
			isProductAdded = true;
		}
		
		return isProductAdded;
	}
	
	public void getProductDetails(){
		
		System.out.println("Fetching Product Details...........");
		
		for(Product product : products){
			if(product != null){
				System.out.println("------------------------------------------");
				System.out.println("Product id is : " + product.getProductId());
				System.out.println("Product name is : " + product.getProductName());
				System.out.println("Brand is : " + product.getBrand());
				System.out.println("Category is : " + product.getCategory());
				System.out.println("Price is : " + product.getPrice());
				System.out.println("Size is : " + product.getSize());
				System.out.println("Color is : " + product.getColor());
				System.out.println("------------------------------------------");
			}
		}
	}
}