class ECommerceExecutor {

	public static void main(String[] args) {
	
		ECommerce ecom = new ECommerce();

		ecom.addProduct("Laptop");
		ecom.addProduct("Smartphone");
		ecom.addProduct("Headphones");
		ecom.addProduct("Smart Watch");
		ecom.addProduct("Power Bank");
		ecom.addProduct("Wireless Earbuds");
		ecom.addProduct("Camera");
		ecom.addProduct("Tripod");
		ecom.addProduct("Speaker");
		ecom.addProduct("TV");
		ecom.addProduct("Refrigerator");
		ecom.addProduct("Washing Machine");
		ecom.addProduct("Air Conditioner");
		ecom.addProduct("Mixer Grinder");
		ecom.addProduct("Iron");
		ecom.addProduct("Vacuum Cleaner");
		ecom.addProduct("Toaster");
		ecom.addProduct("Hair Dryer");
		ecom.addProduct("Geyser");
		ecom.addProduct("Water Purifier");
		ecom.addProduct("Study Table");
		ecom.addProduct("LED Bulb");
		ecom.addProduct("Mattress");
		ecom.addProduct("Bed Sheet");
		ecom.addProduct("Cooking Oil");
		ecom.addProduct("Flour");

		ecom.getProductNames();
		
		int productByIndex = 10;
		String product1 = ecom.getProductByIndex(productByIndex);
		System.out.println("\nThe product in index " + productByIndex + " is: " + product1);
		
		String indexByProduct = "Laptop";
		int index = ecom.getIndexByProduct(indexByProduct);
		System.out.println("\nThe index of " + indexByProduct + " is: " + index);
		
		boolean updatedProduct = ecom.updateProduct("Laptop", "Gaming Laptop");
		System.out.println("\nThe updated product is: " + updatedProduct);
		
		ecom.getProductNames();
		
		boolean deletedProduct = ecom.deleteProduct("Iron");
		System.out.println("\nThe deleted product is: " + deletedProduct);
		
		ecom.getProductNames();
		
		System.out.println("\nThe product names array values..");
		String productNames[] = {
			"Laptop", "Smartphone", "Headphones", "Smart Watch", "Power Bank",
			"Wireless Earbuds", "Camera", "Tripod", "Speaker", "TV",
			"Refrigerator", "Washing Machine", "Air Conditioner", "Mixer Grinder", "Iron",
			"Vacuum Cleaner", "Toaster", "Hair Dryer", "Geyser", "Water Purifier",
			"Study Table", "LED Bulb", "Mattress", "Bed Sheet", "Cooking Oil",
			"Flour"};
		ecom.createProductNames(productNames, 26);
		
		ecom.getProductNames();
		
	}
}