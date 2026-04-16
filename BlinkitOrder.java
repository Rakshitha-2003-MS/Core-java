class BlinkitOrder{

	private int orderId;
	private String itemName;
	private String category;
	private String quantity;
	private String deliveryTime;
	private double price;
	private String storeLocation;
	private String status;
	
	public BlinkitOrder(){
		
	}
	
	public void setOrderId(int orderId){
		this.orderId = orderId;
	}
	public int getOrderId(){
		return this.orderId;
	}
	
	public void setItemName(String itemName){
		this.itemName = itemName;
	}
	public String getItemName(){
		return this.itemName;
	}
	
	public void setCategory(String category){
		this.category = category;
	}
	public String getCategory(){
		return this.category;
	}
	
	public void setQuantity(String quantity){
		this.quantity = quantity;
	}
	public String getQuantity(){
		return this.quantity;
	}
	
	public void setDeliveryTime(String deliveryTime){
		this.deliveryTime = deliveryTime;
	}
	public String getDeliveryTime(){
		return this.deliveryTime;
	}
	
	public void setPrice(double price){
		this.price = price;
	}
	public double getPrice(){
		return this.price;
	}
	
	public void setStoreLocation(String storeLocation){
		this.storeLocation = storeLocation;
	}
	public String getStoreLocation(){
		return this.storeLocation;
	}
	
	public void setStatus(String status){
		this.status = status;
	}
	public String getStatus(){
		return this.status;
	}
}