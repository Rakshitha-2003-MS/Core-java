class OrderDetails {

	private int orderId;
	private String productName;
	private double productPrice;
	private int quantity;
	private String orderDate;
	private String deliveryDate;
	private String orderStatus;

	public void setOrderId(int orderId){
		this.orderId = orderId;
	}
	public int getOrderId(){
		return this.orderId;
	}

	public void setProductName(String productName){
		this.productName = productName;
	}
	public String getProductName(){
		return this.productName;
	}

	public void setProductPrice(double productPrice){
		this.productPrice = productPrice;
	}
	public double getProductPrice(){
		return this.productPrice;
	}

	public void setQuantity(int quantity){
		this.quantity = quantity;
	}
	public int getQuantity(){
		return this.quantity;
	}

	public void setOrderDate(String orderDate){
		this.orderDate = orderDate;
	}
	public String getOrderDate(){
		return this.orderDate;
	}

	public void setDeliveryDate(String deliveryDate){
		this.deliveryDate = deliveryDate;
	}
	public String getDeliveryDate(){
		return this.deliveryDate;
	}

	public void setOrderStatus(String orderStatus){
		this.orderStatus = orderStatus;
	}
	public String getOrderStatus(){
		return this.orderStatus;
	}
}