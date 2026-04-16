class Blinkit{
    
	BlinkitOrder orders[] = new BlinkitOrder[19];
	int index;
	
	public boolean addOrder(BlinkitOrder blinkitOrder){
		boolean isOrderAdded = false;
		
		boolean isIdValid = false;
		boolean isItemValid = false;
		boolean isCategoryValid = false;
		boolean isQuantityValid = false;
		boolean isDeliveryTimeValid = false;
		boolean isPriceValid = false;
		boolean isStoreValid = false;
		boolean isStatusValid = false;
		
		int oId = blinkitOrder.getOrderId();
		if(oId >0){
			isIdValid = true;
		}
		
		String item = blinkitOrder.getItemName();
		if(item != null && !item.isEmpty()){
			isItemValid = true;
		}else{
			System.out.println("Item name not valid");
		}
		
		String category = blinkitOrder.getCategory();
		if(category != null && !category.isEmpty()){
			isCategoryValid = true;
		}else{
			System.out.println("Category not valid");
		}
		
		String quantity = blinkitOrder.getQuantity();
		if(quantity != null && !quantity.isEmpty()){
			isQuantityValid = true;
		}else{
			System.out.println("Quantity not valid");
		}
		
		String deliveryTime = blinkitOrder.getDeliveryTime();
		if(deliveryTime != null && !deliveryTime.isEmpty()){
			isDeliveryTimeValid = true;
		}else{
			System.out.println("Delivery time not valid");
		}
		
		double price = blinkitOrder.getPrice();
		if(price >0){
			isPriceValid = true;
		}else{
			System.out.println("Price not valid");
		}
		
		String store = blinkitOrder.getStoreLocation();
		if(store != null && !store.isEmpty()){
			isStoreValid = true;
		}else{
			System.out.println("Store location not valid");
		}
		
		String status = blinkitOrder.getStatus();
		if(status != null && !status.isEmpty()){
			isStatusValid = true;
		}else{
			System.out.println("Status not valid");
		}
		
		if(isIdValid == true && isItemValid == true && isCategoryValid == true && isQuantityValid == true && 
		   isDeliveryTimeValid == true && isPriceValid == true && isStoreValid == true && isStatusValid == true){
			this.orders[index++] = blinkitOrder;
			isOrderAdded = true;
		}
		
		return isOrderAdded;
	}
	
	public void getOrderDetails(){
		
		System.out.println("Fetching Blinkit Order Details...........");
		
		for(BlinkitOrder blinkitOrder : orders){
			if(blinkitOrder != null){
				System.out.println("------------------------------------------");
				System.out.println("Order id is : " + blinkitOrder.getOrderId());
				System.out.println("Item name is : " + blinkitOrder.getItemName());
				System.out.println("Category is : " + blinkitOrder.getCategory());
				System.out.println("Quantity is : " + blinkitOrder.getQuantity());
				System.out.println("Delivery time is : " + blinkitOrder.getDeliveryTime());
				System.out.println("Price is : Rs." + blinkitOrder.getPrice());
				System.out.println("Store location is : " + blinkitOrder.getStoreLocation());
				System.out.println("Status is : " + blinkitOrder.getStatus());
				System.out.println("------------------------------------------");
			}
		}
	}
}